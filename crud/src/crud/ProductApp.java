package crud;

import java.util.Scanner;

public class ProductApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductService service = new ProductService();

        while (true) {
            System.out.println("\n--- PRODUCT CRUD MENU ---");
            System.out.println("1. Add Product");
            System.out.println("2. List Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    service.addProduct(new Product(id, name, price, qty));
                    break;

                case 2:
                    service.listProducts();
                    break;

                case 3:
                    System.out.print("Enter Product ID to update: ");
                    int uid = sc.nextInt();

                    System.out.print("New Name: ");
                    sc.nextLine();
                    String newName = sc.nextLine();

                    System.out.print("New Price: ");
                    double newPrice = sc.nextDouble();

                    System.out.print("New Quantity: ");
                    int newQty = sc.nextInt();

                    service.updateProduct(uid, newName, newPrice, newQty);
                    break;

                case 4:
                    System.out.print("Enter Product ID to delete: ");
                    int did = sc.nextInt();
                    service.deleteProduct(did);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

