package ecommerce;

import java.util.List;
import java.util.Scanner;

public class ProductView {
    private final Scanner scanner = new Scanner(System.in);

    public Product createProduct() {
        Product product = new Product();

        System.out.print("Enter Product ID: ");
        product.setProductId(scanner.nextLine());

        System.out.print("Enter Product Name: ");
        product.setName(scanner.nextLine());

        System.out.print("Enter Product Price: ");
        product.setPrice(scanner.nextDouble());
        scanner.nextLine(); // consume newline

        return product;
    }

    public void displayProducts(List<Product> productList) {
        System.out.println("\n--- Product Catalog ---");
        for (Product p : productList) {
            System.out.println("ID: " + p.getProductId());
            System.out.println("Name: " + p.getName());
            System.out.println("Price: ₹" + p.getPrice());
            System.out.println("-------------------------");
        }
    }

    public String askProductId() {
        System.out.print("Enter Product ID to add to Cart: ");
        return scanner.nextLine();
    }

    public void displayCart(List<Product> cartList) {
        System.out.println("\n--- Your Cart ---");
        if (cartList.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }
        for (Product p : cartList) {
            System.out.println("Name: " + p.getName() + " | Price: ₹" + p.getPrice());
        }
    }
}