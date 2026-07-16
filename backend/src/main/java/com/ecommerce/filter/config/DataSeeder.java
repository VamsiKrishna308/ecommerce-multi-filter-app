package com.ecommerce.filter.config;

import com.ecommerce.filter.entity.Product;
import com.ecommerce.filter.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

/**
 * Seeds the master product inventory with representative demo data on first
 * startup so the multi-filter sidebar has a realistic dataset to exercise
 * (multiple categories, a wide price spread, and a full range of ratings).
 * Runs only when the products table is empty, so it never duplicates data
 * on subsequent restarts.
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DataSeeder(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {
        if (productRepository.count() > 0) {
            return;
        }

        List<Product> products = List.of(
                product("Wireless Noise-Cancelling Headphones", "Electronics", "149.99", 4.5, 25,
                        "https://picsum.photos/seed/headphones/400/300", "Over-ear headphones with active noise cancellation."),
                product("4K Ultra HD Smart TV 55\"", "Electronics", "499.00", 4.2, 12,
                        "https://picsum.photos/seed/tv/400/300", "55-inch 4K smart television with HDR support."),
                product("Mechanical Gaming Keyboard", "Electronics", "89.99", 4.6, 40,
                        "https://picsum.photos/seed/keyboard/400/300", "RGB backlit mechanical keyboard with blue switches."),
                product("Bluetooth Portable Speaker", "Electronics", "39.50", 3.8, 60,
                        "https://picsum.photos/seed/speaker/400/300", "Compact waterproof speaker with 12-hour battery life."),
                product("Smartphone 128GB", "Electronics", "699.00", 4.4, 18,
                        "https://picsum.photos/seed/phone/400/300", "Flagship smartphone with triple camera setup."),
                product("Wireless Charging Pad", "Electronics", "19.99", 3.5, 80,
                        "https://picsum.photos/seed/charger/400/300", "10W fast wireless charger compatible with most phones."),

                product("Men's Slim Fit Denim Jacket", "Apparel", "59.99", 4.1, 30,
                        "https://picsum.photos/seed/jacket/400/300", "Classic denim jacket with a modern slim fit."),
                product("Women's Wool Blend Coat", "Apparel", "129.00", 4.7, 15,
                        "https://picsum.photos/seed/coat/400/300", "Warm wool blend coat, perfect for winter."),
                product("Cotton Crew Neck T-Shirt", "Apparel", "14.99", 4.0, 100,
                        "https://picsum.photos/seed/tshirt/400/300", "Soft breathable cotton t-shirt, available in multiple colors."),
                product("Slim Fit Chino Trousers", "Apparel", "44.50", 3.9, 45,
                        "https://picsum.photos/seed/trousers/400/300", "Versatile chino trousers for casual or smart-casual wear."),
                product("Hooded Fleece Sweatshirt", "Apparel", "34.99", 4.3, 55,
                        "https://picsum.photos/seed/hoodie/400/300", "Cozy fleece hoodie with front kangaroo pocket."),
                product("Summer Floral Dress", "Apparel", "49.99", 4.2, 20,
                        "https://picsum.photos/seed/dress/400/300", "Lightweight floral dress ideal for summer days."),

                product("Running Shoes - Lightweight Mesh", "Footwear", "79.99", 4.5, 35,
                        "https://picsum.photos/seed/running/400/300", "Breathable mesh running shoes with cushioned sole."),
                product("Leather Chelsea Boots", "Footwear", "119.00", 4.6, 22,
                        "https://picsum.photos/seed/boots/400/300", "Classic leather Chelsea boots with elastic side panels."),
                product("Canvas Sneakers", "Footwear", "34.99", 3.7, 70,
                        "https://picsum.photos/seed/sneakers/400/300", "Everyday canvas sneakers with rubber sole."),
                product("Trail Hiking Shoes", "Footwear", "94.50", 4.4, 28,
                        "https://picsum.photos/seed/hiking/400/300", "Durable hiking shoes with reinforced ankle support."),
                product("Flip Flops - Comfort Sole", "Footwear", "12.99", 3.2, 90,
                        "https://picsum.photos/seed/flipflops/400/300", "Lightweight flip flops with cushioned comfort sole."),

                product("Non-Stick Cookware Set (10-Piece)", "Home & Kitchen", "89.00", 4.3, 18,
                        "https://picsum.photos/seed/cookware/400/300", "Durable non-stick cookware set for everyday cooking."),
                product("Stainless Steel Electric Kettle", "Home & Kitchen", "29.99", 4.1, 50,
                        "https://picsum.photos/seed/kettle/400/300", "Fast-boiling electric kettle with auto shut-off."),
                product("Memory Foam Pillow (2-Pack)", "Home & Kitchen", "24.99", 4.0, 65,
                        "https://picsum.photos/seed/pillow/400/300", "Ergonomic memory foam pillows for better sleep support."),
                product("Robot Vacuum Cleaner", "Home & Kitchen", "249.99", 4.5, 14,
                        "https://picsum.photos/seed/vacuum/400/300", "Smart robot vacuum with app-controlled scheduling."),

                product("Bestselling Mystery Novel", "Books", "12.99", 4.6, 100,
                        "https://picsum.photos/seed/mystery/400/300", "A gripping mystery novel that topped bestseller charts."),
                product("Self-Help Productivity Guide", "Books", "16.99", 3.9, 75,
                        "https://picsum.photos/seed/selfhelp/400/300", "Practical strategies for building better daily habits."),
                product("Illustrated Children's Storybook", "Books", "9.99", 4.8, 120,
                        "https://picsum.photos/seed/storybook/400/300", "Beautifully illustrated storybook for young readers."),
                product("Science Fiction Anthology", "Books", "19.99", 4.2, 40,
                        "https://picsum.photos/seed/scifi/400/300", "A curated anthology of short science fiction stories.")
        );

        productRepository.saveAll(products);
    }

    private Product product(String name, String category, String price, double rating, int stock,
                             String imageUrl, String description) {
        return Product.builder()
                .name(name)
                .category(category)
                .price(new BigDecimal(price))
                .rating(rating)
                .stock(stock)
                .imageUrl(imageUrl)
                .description(description)
                .build();
    }
}
