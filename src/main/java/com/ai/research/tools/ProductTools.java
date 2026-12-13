package com.ai.research.tools;

import com.ai.research.entity.Category;
import com.ai.research.entity.Product;
import com.ai.research.repository.CategoryRepository;
import com.ai.research.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
public class ProductTools {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Tool(
            name = "getAvailableProductSummary",
            description = """
        Get the names of all currently available products and their total count.

        Use this tool when the user asks:
        - Show all available products.
        - List all in-stock product names.
        - How many products are available?
        - Give me all available product names and the total count.
        - Show the product list with its total number.

        Available means products with stock quantity greater than zero.
        Returns product names and the total number of matching products.
        """
    )
    public ProductSummary getAvailableProductSummary() {
        List<Product> products =
                productRepository.findByStockQuantityGreaterThan(0);

        List<String> names = products.stream()
                .map(Product::getName)
                .toList();

        return new ProductSummary(names, names.size());
    }

    @Tool(
            name = "getAllProducts",
            description = """
        Retrieve all products from the product catalog,
        including product names, prices, categories, and stock quantities.

        Use when the user asks for all products, the complete product list,
        every product, or all product information.

        This tool does not filter out products with zero stock.
        """
    )
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Tool(description = "Get all available product categories")
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Tool(description = "Search products by name (case-insensitive partial match)")
    public List<Product> searchProductsByName(
            @ToolParam(description = "Product name or keyword to search for") String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    @Tool(description = "Find all products in a specific category by category name")
    public List<Product> getProductsByCategory(
            @ToolParam(description = "Exact category name, e.g. Electronics, Books") String categoryName) {
        return productRepository.findByCategoryNameIgnoreCase(categoryName);
    }

    @Tool(description = "Find products within a given price range")
    public List<Product> getProductsByPriceRange(
            @ToolParam(description = "Minimum price") BigDecimal minPrice,
            @ToolParam(description = "Maximum price") BigDecimal maxPrice) {
        return productRepository.findByPriceBetween(minPrice, maxPrice);
    }

    @Tool(description = "Find products that are currently in stock (stock quantity greater than 0)")
    public List<Product> getInStockProducts() {
        return productRepository.findByStockQuantityGreaterThan(0);
    }
}
record ProductSummary(
        List<String> productNames,
        long totalCount
) {}