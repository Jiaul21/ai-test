
package com.ai.research.service;

import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import lombok.RequiredArgsConstructor;

import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class KnowledgeService {

    private final VectorStore vectorStore;
    private final EmbeddingModel embeddingModel;

    // -----------------------------------------------
    // CONFIGURATION
    // -----------------------------------------------

    private static final int MAX_CHUNK_CHARS = 1800;

    private static final int SEMANTIC_TOP_K = 3;

    private static final double SIMILARITY_THRESHOLD = 0.55;

    private static final int SEARCH_TOP_K = 5;

    // -----------------------------------------------
    // 1. TOKEN-BASED SPLITTER
    // -----------------------------------------------

    private final TokenTextSplitter tokenBasedSplitter =
            TokenTextSplitter.builder()
                    .withChunkSize(400)
                    .withChunkOverlap(50)
                    .withMinChunkSizeChars(100)
                    .withMinChunkLengthToEmbed(10)
                    .withKeepSeparator(true)
                    .build();

    public List<Document> splitBasedOnToken(Document document) {

        if (document == null || !StringUtils.hasText(document.getText())) {
            return List.of();
        }

        return tokenBasedSplitter.apply(List.of(document));
    }

    // -----------------------------------------------
    // 2. STRUCTURE-BASED SPLITTER
    // -----------------------------------------------

    public List<Document> splitBasedOnStructure(Document document) {

        if (document == null || !StringUtils.hasText(document.getText())) {
            return List.of();
        }

        String text = document.getText();

        // Separate paragraphs using blank lines.
        String[] paragraphs = text.split("\\R\\s*\\R");

        List<Document> chunks = new ArrayList<>();

        StringBuilder currentChunk = new StringBuilder();

        for (String paragraph : paragraphs) {

            paragraph = paragraph.trim();

            if (paragraph.isEmpty()) {
                continue;
            }

            // A single paragraph is too large.
            // Use token splitting instead of recursively calling
            // the structure splitter.
            if (paragraph.length() > MAX_CHUNK_CHARS) {

                addChunk(chunks, currentChunk, document);

                Document largeParagraph =
                        new Document(paragraph, document.getMetadata());

                chunks.addAll(splitBasedOnToken(largeParagraph));

                continue;
            }

            int additionalLength = paragraph.length();

            if (!currentChunk.isEmpty()) {
                additionalLength += 2;
            }

            // Start another chunk when the maximum size is exceeded.
            if (!currentChunk.isEmpty()
                    && currentChunk.length() + additionalLength
                    > MAX_CHUNK_CHARS) {

                addChunk(chunks, currentChunk, document);
            }

            if (!currentChunk.isEmpty()) {
                currentChunk.append("\n\n");
            }

            currentChunk.append(paragraph);
        }

        addChunk(chunks, currentChunk, document);

        return chunks;
    }


    // -----------------------------------------------
    // 3. SEMANTIC-BASED SPLITTER
    // -----------------------------------------------

    public List<Document> splitBasedOnSemantic(Document document) {

        if (document == null || !StringUtils.hasText(document.getText())) {
            return List.of();
        }

        List<String> sentences = extractSentences(document.getText());

        if (sentences.isEmpty()) {
            return List.of();
        }

        if (sentences.size() == 1) {
            return splitBasedOnToken(document);
        }

        // Generate one embedding for each sentence.
        List<float[]> embeddings = embeddingModel.embed(sentences);

        validateEmbeddings(embeddings, sentences.size());

        List<Document> semanticChunks = new ArrayList<>();

        // Sentences and embeddings belonging to the current chunk.
        List<float[]> currentEmbeddings = new ArrayList<>();

        StringBuilder currentText = new StringBuilder();

        // Running sum of current sentence embeddings.
        // This avoids recalculating the centroid from scratch.
        double[] embeddingSum =
                new double[embeddings.getFirst().length];

        for (int i = 0; i < sentences.size(); i++) {

            String sentence = sentences.get(i);

            float[] candidateEmbedding = embeddings.get(i);

            boolean shouldSplit = false;

            if (!currentEmbeddings.isEmpty()) {

                // Compare the candidate against all existing
                // sentences in the current chunk.
                double topKSimilarity = calculateTopKSimilarity(
                        candidateEmbedding,
                        currentEmbeddings,
                        SEMANTIC_TOP_K
                );

                // Compare the candidate against the overall
                // meaning (centroid) of the current chunk.
                float[] centroid = calculateCentroid(
                        embeddingSum,
                        currentEmbeddings.size()
                );

                double centroidSimilarity = cosineSimilarity(
                        candidateEmbedding,
                        centroid
                );

                boolean semanticallyRelated =
                        topKSimilarity >= SIMILARITY_THRESHOLD
                                && centroidSimilarity >= SIMILARITY_THRESHOLD;

                // Include the separator space in the size calculation.
                int additionalLength = sentence.length() + 1;

                boolean sizeExceeded =
                        currentText.length() + additionalLength
                                > MAX_CHUNK_CHARS;

                shouldSplit = !semanticallyRelated || sizeExceeded;
            }

            // Finalize the previous chunk if necessary.
            if (shouldSplit) {

                addChunk(semanticChunks, currentText, document);

                currentEmbeddings.clear();

                Arrays.fill(embeddingSum, 0.0);
            }

            // Add the candidate sentence to the current chunk.
            if (!currentText.isEmpty()) {
                currentText.append(" ");
            }

            currentText.append(sentence);

            currentEmbeddings.add(candidateEmbedding);

            // Update the running embedding sum.
            addToEmbeddingSum(embeddingSum, candidateEmbedding);
        }

        // Add the final semantic chunk.
        addChunk(semanticChunks, currentText, document);

        // Apply token-based safety splitting.
        // This ensures that large chunks do not exceed
        // the configured token limit.
        List<Document> finalChunks = new ArrayList<>();

        for (Document chunk : semanticChunks) {

            finalChunks.addAll(
                    splitBasedOnToken(chunk)
            );
        }

        return finalChunks;
    }

    // -----------------------------------------------
    // SEMANTIC SIMILARITY HELPERS
    // -----------------------------------------------

    /**
     * Calculates the average similarity of the candidate
     * against its top-K most similar sentences.
     */
    private double calculateTopKSimilarity(
            float[] candidate,
            List<float[]> existingEmbeddings,
            int topK
    ) {

        List<Double> similarities = new ArrayList<>();

        for (float[] existing : existingEmbeddings) {

            similarities.add(
                    cosineSimilarity(candidate, existing)
            );
        }

        // Highest similarity first.
        similarities.sort(Comparator.reverseOrder());

        int count = Math.min(topK, similarities.size());

        return similarities.stream()
                .limit(count)
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);
    }

    /**
     * Adds a sentence embedding to the running sum.
     */
    private void addToEmbeddingSum(
            double[] sum,
            float[] embedding
    ) {

        if (sum.length != embedding.length) {
            throw new IllegalArgumentException(
                    "Embedding dimensions do not match."
            );
        }

        for (int i = 0; i < embedding.length; i++) {
            sum[i] += embedding[i];
        }
    }

    /**
     * Calculates the centroid from the running embedding sum.
     */
    private float[] calculateCentroid(
            double[] embeddingSum,
            int embeddingCount
    ) {

        if (embeddingCount <= 0) {
            throw new IllegalArgumentException(
                    "Cannot calculate centroid of an empty chunk."
            );
        }

        float[] centroid = new float[embeddingSum.length];

        for (int i = 0; i < embeddingSum.length; i++) {

            centroid[i] =
                    (float) (embeddingSum[i] / embeddingCount);
        }

        return centroid;
    }

    /**
     * Validates embedding count, dimensions and values.
     */
    private void validateEmbeddings(
            List<float[]> embeddings,
            int expectedCount
    ) {

        if (embeddings == null || embeddings.size() != expectedCount) {
            throw new IllegalStateException(
                    "Sentence count and embedding count do not match."
            );
        }

        if (embeddings.isEmpty()
                || embeddings.getFirst() == null
                || embeddings.getFirst().length == 0) {

            throw new IllegalStateException(
                    "Embedding vectors must not be empty."
            );
        }

        int expectedDimensions = embeddings.getFirst().length;

        for (float[] embedding : embeddings) {

            if (embedding == null
                    || embedding.length != expectedDimensions) {

                throw new IllegalStateException(
                        "Embedding dimensions do not match."
                );
            }

            for (float value : embedding) {

                if (!Float.isFinite(value)) {
                    throw new IllegalStateException(
                            "Embedding contains an invalid numeric value."
                    );
                }
            }
        }
    }

    // -----------------------------------------------
    // SENTENCE EXTRACTION
    // -----------------------------------------------

    private List<String> extractSentences(String text) {

        List<String> sentences = new ArrayList<>();

        if (!StringUtils.hasText(text)) {
            return sentences;
        }

        BreakIterator iterator =
                BreakIterator.getSentenceInstance(Locale.ENGLISH);

        iterator.setText(text);

        int start = iterator.first();

        for (int end = iterator.next();
             end != BreakIterator.DONE;
             start = end, end = iterator.next()) {

            String sentence =
                    text.substring(start, end).trim();

            if (!sentence.isEmpty()) {
                sentences.add(sentence);
            }
        }

        return sentences;
    }

    // -----------------------------------------------
    // COSINE SIMILARITY
    // -----------------------------------------------

    private double cosineSimilarity(float[] a, float[] b) {

        if (a == null || b == null || a.length != b.length) {
            throw new IllegalArgumentException(
                    "Embedding dimensions do not match."
            );
        }

        double dotProduct = 0.0;

        double normA = 0.0;

        double normB = 0.0;

        for (int i = 0; i < a.length; i++) {

            dotProduct += a[i] * b[i];

            normA += a[i] * a[i];

            normB += b[i] * b[i];
        }

        if (normA == 0.0 || normB == 0.0) {
            return 0.0;
        }

        return dotProduct /
                (Math.sqrt(normA) * Math.sqrt(normB));
    }

    // -----------------------------------------------
    // COMMON CHUNK HELPER
    // -----------------------------------------------

    private void addChunk(
            List<Document> chunks,
            StringBuilder content,
            Document original
    ) {

        if (!content.isEmpty()) {

            chunks.add(
                    new Document(
                            content.toString().trim(),
                            original.getMetadata()
                    )
            );

            content.setLength(0);
        }
    }

    // -----------------------------------------------
    // INGESTION
    // -----------------------------------------------

    public List<Document> ingestText(
            String source,
            String text,
            ChunkingStrategy strategy
    ) {

        if (!StringUtils.hasText(source)) {
            throw new IllegalArgumentException(
                    "Source must not be empty."
            );
        }

        if (!StringUtils.hasText(text)) {
            throw new IllegalArgumentException(
                    "Document text must not be empty."
            );
        }

        if (strategy == null) {
            throw new IllegalArgumentException(
                    "Chunking strategy must not be null."
            );
        }

        Document document = new Document(
                text,
                Map.of("source", source.trim())
        );

        List<Document> chunks = switch (strategy) {

            case TOKEN ->
                    splitBasedOnToken(document);

            case STRUCTURE ->
                    splitBasedOnStructure(document);

            case SEMANTIC ->
                    splitBasedOnSemantic(document);
        };

        if (chunks.isEmpty()) {
            throw new IllegalStateException(
                    "No chunks were generated."
            );
        }

        // Spring AI generates embeddings and stores the chunks.
//        vectorStore.add(chunks);

        return chunks;
    }

    // -----------------------------------------------
    // SIMILARITY SEARCH
    // -----------------------------------------------

    public List<Document> search(String question) {

        if (!StringUtils.hasText(question)) {
            throw new IllegalArgumentException(
                    "Search question must not be empty."
            );
        }

        SearchRequest searchRequest =
                SearchRequest.builder()
                        .query(question)
                        .topK(SEARCH_TOP_K)
                        .build();

        return vectorStore.similaritySearch(searchRequest);
    }
}
