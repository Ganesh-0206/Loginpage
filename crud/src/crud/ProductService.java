package crud;

import java.util.ArrayList;

public class ProductService {

    ArrayList<Product> products = new ArrayList<>();

    // POST /product/add
    public void addProduct(Product p) {
        products.add(p);
        System.out.println("Product Added Successfully!");
    }

    // GET /product/list
    public void listProducts() {
        if (products.isEmpty()) {
            System.out.println("No products found!");
        } else {
            for (Product p : products) {
                System.out.println(p);
            }
        }
    }

    // PUT /product/update/{id}
    public void updateProduct(int id, String name, double price, int qty) {
        for (Product p : products) {
            if (p.getId() == id) {
                p.setName(name);
                p.setPrice(price);
                p.setQty(qty);
                System.out.println("Product Updated!");
                return;
            }
        }
        System.out.println("Product not found!");
    }

    // DELETE /product/delete/{id}
    public void deleteProduct(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                products.remove(p);
                System.out.println("Product Deleted!");
                return;
            }
        }
        System.out.println("Product not found!");
    }
}

