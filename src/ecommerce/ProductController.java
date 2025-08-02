package ecommerce;

import java.util.ArrayList;
import java.util.List;

public class ProductController {
    private final List<Product> productCatalog;
    private final List<Product> cart;
    private final ProductView productView;

    public ProductController() {
        productCatalog = new ArrayList<>();
        cart = new ArrayList<>();
        productView = new ProductView();
    }

    public void addProductToCatalog() {
        Product product = productView.createProduct();
        productCatalog.add(product);
        System.out.println("Product added to catalog successfully!");
    }

    public void displayProductCatalog() {
        productView.displayProducts(productCatalog);
    }

    public void addToCart() {
        String id = productView.askProductId();
        for (Product p : productCatalog) {
            if (p.getProductId().equalsIgnoreCase(id)) {
                cart.add(p);
                System.out.println("Product added to cart.");
                return;
            }
        }
        System.out.println("Product not found in catalog.");
    }

    public void viewCart() {
        productView.displayCart(cart);
    }
}