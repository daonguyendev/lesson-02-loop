package com.codegym.loop_statements;

import java.util.Scanner;

public class DoWhile {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("--- Product Management ---");
        System.out.println("List of function:");
        System.out.println("1. Listing products");
        System.out.println("2. Find product by name");
        System.out.println("3. Sort product by create date");
        System.out.println("4. Create a new product");
        System.out.println("5. Update an exsiting product");
        System.out.println("6. Remove a product");
        System.out.println("7. Exist");
        System.out.print("-> Please choose your function: ");
        int choose = scanner.nextInt();

        do {
            switch (choose) {
                case 1:
                    displayProducts();
                    break;
                case 2:
                    System.out.print("Enter product name: ");
                    String name = scanner.nextLine();
                    findProductByName(name);
                    break;
                case 3:
                    System.out.print("After sorting by name: ");
                    sortProductsByName();
                    break;
                case 4:
                    addNewProduct();
                    break;
                case 5:
                    System.out.print("Enter product id: ");
                    int updatingId = scanner.nextInt();
                    updateProduct(updatingId);
                    break;
                case 6:
                    System.out.print("Enter product id: ");
                    int deletingId = scanner.nextInt();
                    deleteProduct(deletingId);
                    break;
                default:
                    System.out.println("Invalid function!");
                    break;
            }

            if (choose == 7) {
                break;
            }

            System.out.println("\n--- Product Management ---");
            System.out.println("List of function:");
            System.out.println("1. Listing products");
            System.out.println("2. Find product by name");
            System.out.println("3. Sort product by create date");
            System.out.println("4. Create a new product");
            System.out.println("5. Update an exsiting product");
            System.out.println("6. Remove a product");
            System.out.println("7. Exist");
            System.out.print("-> Please choose your function: ");
            choose = scanner.nextInt();
        } while (choose != 7);
    }

    public static void displayProducts() {
        System.out.println("Function 1 is implementing...");
    }

    public static void findProductByName(String name) {
        System.out.println("Function 2 is implementing...");
    }

    public static void sortProductsByName() {
        System.out.println("Function 3 is implementing...");
    }

    public static void addNewProduct() {
        System.out.println("Function 4 is implementing...");
    }

    public static void updateProduct(int productId) {
        System.out.println("Function 5 is implementing...");
    }

    public static void deleteProduct(int productId) {
        System.out.println("Function 6 is implementing...");
    }
}
