package com.food.user;

import java.util.Scanner;
import com.food.model.FoodOrder;
import com.food.service.FoodOrderService;

public class FoodOrderServiceTester {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FoodOrderService service = new FoodOrderService();

        while (true) {
            System.out.println("Press 1 to place an order");
            System.out.println("Press 2 to print the bill");
            System.out.println("Press 3 to exit");
            System.out.print("Enter your choice: ");
            int choice = 0;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Enter order ID: ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter customer name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter food item: ");
                        String food = sc.nextLine();
                        System.out.print("Enter quantity: ");
                        int qty = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter price per item: ");
                        double price = Double.parseDouble(sc.nextLine());
                        System.out.print("Enter phone number: ");
                        String phone = sc.nextLine();

                        FoodOrder order = new FoodOrder(id, name, food, qty, price, phone);
                        boolean inserted = service.addOrder(order);
                        if (inserted) {
                            System.out.println("✅ Order added successfully.\n");
                        } else {
                            System.out.println("❌ Order not added. Check console for errors.\n");
                        }

                    } catch (Exception e) {
                        System.out.println("⚠️ Error: " + e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        System.out.print("Enter phone number to print bill: ");
                        String phone = sc.nextLine();

                        System.out.print("Enter name (for display): ");
                        String name = sc.nextLine();

                        // Dummy order for bill calculation
                        System.out.print("Enter quantity: ");
                        int qty = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter price per item: ");
                        double price = Double.parseDouble(sc.nextLine());

                        FoodOrder order = new FoodOrder(0, name, "", qty, price, phone);
                        service.printBill(order);
                    } catch (Exception e) {
                        System.out.println("⚠️ Error printing bill: " + e.getMessage());
                    }
                    break;

                case 3:
                    System.out.println("👋 Exiting... Thank you!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("❌ Invalid choice. Try again.\n");
            }
        }
    }
}
