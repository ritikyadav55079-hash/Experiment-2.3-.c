// File: ProductStreamOps.java
import java.util.*;
import java.util.stream.*;

class Product {
    private int id;
    private String name;
    private String category;
    private double price;

    public Product(int id, String name, String category, double price) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + category + " | " + price;
    }
}

public class ProductStreamOps {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
            new Product(1, "Laptop", "Electronics", 75000),
            new Product(2, "Phone", "Electronics", 60000),
            new Product(3, "Shirt", "Clothing", 1500),
            new Product(4, "Jeans", "Clothing", 2000),
            new Product(5, "Fridge", "Appliances", 45000),
            new Product(6, "TV", "Electronics", 55000)
        );

        // 1️⃣ Group by Category
        System.out.println("\n--- Products Grouped by Category ---");
        Map<String, List<Product>> grouped = products.stream()
                .collect(Collectors.groupingBy(Product::getCategory));
        grouped.forEach((category, list) -> {
            System.out.println("\n" + category + ":");
            list.forEach(System.out::println);
        });

        // 2️⃣ Find most expensive product
        System.out.println("\n--- Most Expensive Product ---");
        products.stream()
                .max(Comparator.comparingDouble(Product::getPrice))
                .ifPresent(System.out::println);

        // 3️⃣ Calculate average price by category
        System.out.println("\n--- Average Price by Category ---");
        Map<String, Double> avgPrice = products.stream()
                .collect(Collectors.groupingBy(Product::getCategory,
                        Collectors.averagingDouble(Product::getPrice)));
        avgPrice.forEach((category, avg) ->
                System.out.println(category + " → ₹" + avg));
    }
}
