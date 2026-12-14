
package Tomato;

import java.util.*;

import Tomato.models.*;
import Tomato.strategies.*;
import Tomato.TomatoOrchestrator;
public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        Restaurent r1 = new Restaurent("Tomato Kitchen", "Madhapur, Hyderabad");
        Restaurent r2 = new Restaurent("Food Palace", "Gachibowli, Hyderabad");
        Restaurent r3 = new Restaurent("Spice Hub", "Kukatpally, Hyderabad");

        MenuItem pizza = new MenuItem("M01", "Pizza", 250);
        MenuItem burger = new MenuItem("M02", "Burger", 150);
        MenuItem pasta = new MenuItem("M03", "Pasta", 200);

        r1.addMenuItem(pizza);
        r1.addMenuItem(burger);
        r1.addMenuItem(pasta);

        r2.addMenuItem(new MenuItem("M04", "Biryani", 220));
        r2.addMenuItem(new MenuItem("M05", "Fried Rice", 180));

        r3.addMenuItem(new MenuItem("M06", "Dosa", 80));
        r3.addMenuItem(new MenuItem("M07", "Idli", 50));

        // User details
        System.out.println("================================");
        System.out.println("       TOMATO FOOD ORDERING");
        System.out.println("================================");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your address: ");
        String address = sc.nextLine();

        User user = new User(101, name, address);

        List<Restaurent> restaurants =
            Arrays.asList(r1, r2, r3);

        System.out.println("\nAvailable Restaurants:");

        for (int i = 0; i < restaurants.size(); i++) {
            System.out.println((i + 1) + ". "
                + restaurants.get(i).getName()
                + " - " + restaurants.get(i).getLocation());
        }

        System.out.print("\nChoose restaurant: ");
        int restaurantChoice = sc.nextInt();

        if (restaurantChoice < 1 ||
            restaurantChoice > restaurants.size()) {
            System.out.println("Invalid restaurant selection!");
            return;
        }

        Restaurent selectedRestaurant =
            restaurants.get(restaurantChoice - 1);

        // Menu selection
        System.out.println("\nMenu - "
            + selectedRestaurant.getName());

        List<MenuItem> menu = selectedRestaurant.getMenu();
        List<MenuItem> selectedItems = new ArrayList<>();

        for (int i = 0; i < menu.size(); i++) {
            MenuItem item = menu.get(i);

            System.out.println((i + 1) + ". "
                + item.getName()
                + " - ₹" + item.getPrice());
        }

        while (true) {
            System.out.print(
                "\nChoose item number (0 to finish): ");

            int choice = sc.nextInt();

            if (choice == 0) {
                break;
            }

            if (choice < 1 || choice > menu.size()) {
                System.out.println("Invalid item!");
                continue;
            }

            MenuItem item = menu.get(choice - 1);
            selectedItems.add(item);

            System.out.println(item.getName() + " added to cart!");
        }

        if (selectedItems.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }

        double total = 0;

        System.out.println("\n========== YOUR CART ==========");

        for (MenuItem item : selectedItems) {
            System.out.println(item.getName()
                + " - ₹" + item.getPrice());

            total += item.getPrice();
        }

        System.out.println("Total: ₹" + total);

        System.out.println("\n1. Delivery");
        System.out.println("2. Pickup");

        System.out.print("Choose order type: ");
        int orderChoice = sc.nextInt();

        String orderType =
            orderChoice == 1 ? "Delivery" : "Pickup";

        System.out.println("\nPayment Methods:");
        System.out.println("1. UPI");
        System.out.println("2. Credit Card");

        System.out.print("Choose payment method: ");
        int paymentChoice = sc.nextInt();

        PaymentStrategy paymentStrategy;

        if (paymentChoice == 1) {
            System.out.print("Enter UPI mobile number: ");
            String mobile = sc.next();

            paymentStrategy = new UpiPaymentStrategy(mobile);

        } else {
            System.out.print("Enter card number: ");
            String card = sc.next();

            paymentStrategy = new CreditCardPayment(card);
        }

        System.out.println("\nOrder Timing:");
        System.out.println("1. Immediate Order");
        System.out.println("2. Scheduled Order");

        System.out.print("Choose option: ");
        int timingChoice = sc.nextInt();

        String scheduleTime = "";

        if (timingChoice == 2) {
            System.out.print("Enter scheduled time: ");
            scheduleTime = sc.next();
        }

        TomatoOrchestrator orchestrator =
            new TomatoOrchestrator();

        orchestrator.placeOrder(
            user,
            selectedRestaurant,
            selectedItems,
            orderType,
            paymentStrategy,
            timingChoice == 2,
            scheduleTime
        );

        sc.close();
    }
}
