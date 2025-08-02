package ecommerce;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProductController controller = new ProductController();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- E-Commerce Product Catalog ---");
            System.out.println("1. Add Product to Catalog");
            System.out.println("2. View Product Catalog");
            System.out.println("3. Add Product to Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    controller.addProductToCatalog();
                    break;
                case 2:
                    controller.displayProductCatalog();
                    break;
                case 3:
                    controller.addToCart();
                    break;
                case 4:
                    controller.viewCart();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}