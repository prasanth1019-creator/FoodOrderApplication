package com.foodapp.main;

import com.foodapp.model.*;
import com.foodapp.payment.CashPayment;
import com.foodapp.payment.Payment;
import com.foodapp.payment.UpiPayment;
import com.foodapp.service.*;

import java.util.HashMap;
import java.util.Scanner;

public class FoodApp {
    private Scanner sc = new Scanner(System.in);
    private UserService userService = new UserServiceImpl();
    private RestaurantService restaurantService = new RestaurantServiceImpl();
    private OrderService orderService = new OrderServiceImpl();
    private HashMap<String, Discount> discounts = new HashMap<>();

    private Customer customer;              // login panna customer
    private Cart cart;
    private Restaurant selectedRestaurant;

    public void startProgram() {
        loadData();
        boolean running = true;
        while (running) {
            System.out.println("\n===== FoodApp =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            try {
                switch (readNumber()) {
                    case 1:
                        register();
                        break;
                    case 2:
                        login();
                        break;
                    case 0:
                        running = false;
                        System.out.println("Thank you for using FoodApp!");
                        break;
                    default:
                        System.out.println("Invalid choice");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void register() {
        String name = readText("Name: ");
        String phone = readText("Phone: ");
        String email = readText("Email: ");
        String password = readText("Password: ");
        Address address = readAddress();
        userService.register(name, phone, email, password, address);
        System.out.println("Registered. Please login.");
    }

    private void login() {
        String email = readText("Email: ");
        String password = readText("Password: ");
        User user = userService.login(email, password);
        System.out.println("Welcome, " + user.getName() + "!");

        if (user instanceof Admin) {
            adminMenu();
        } else if (user instanceof Customer) {
            customer = (Customer) user;
            cart = new Cart(customer);
            selectedRestaurant = null;
            customerMenu();
        }
    }

    private void customerMenu() {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n--- Customer Menu ---");
            System.out.println("1. View restaurants");
            System.out.println("2. Select restaurant");
            System.out.println("3. Add item to cart");
            System.out.println("4. View cart");
            System.out.println("5. Apply discount");
            System.out.println("6. Change delivery address");
            System.out.println("7. Place order");
            System.out.println("8. My orders");
            System.out.println("9. Cancel order");
            System.out.println("0. Logout");
            System.out.print("Enter choice: ");
            try {
                switch (readNumber()) {
                    case 1:
                        restaurantService.showAllRestaurants();
                        break;
                    case 2:
                        selectRestaurant();
                        break;
                    case 3:
                        addToCart();
                        break;
                    case 4:
                        cart.showCart();
                        break;
                    case 5:
                        applyDiscount();
                        break;
                    case 6:
                        cart.setDeliveryAddress(readAddress());
                        break;
                    case 7:
                        placeOrder();
                        break;
                    case 8:
                        orderService.showOrdersOf(customer);
                        break;
                    case 9:
                        System.out.print("Order id: ");
                        orderService.cancelOrder(readNumber(), customer);
                        break;
                    case 0:
                        loggedIn = false;
                        break;
                    default:
                        System.out.println("Invalid choice");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void adminMenu() {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. View all orders");
            System.out.println("2. Start preparing");
            System.out.println("3. Send for delivery");
            System.out.println("4. Complete delivery");
            System.out.println("5. Search orders by address");
            System.out.println("6. Add restaurant");
            System.out.println("7. Add menu item");
            System.out.println("8. Change item availability");
            System.out.println("0. Logout");
            System.out.print("Enter choice: ");
            try {
                switch (readNumber()) {
                    case 1:
                        orderService.showAllOrders();
                        break;
                    case 2:
                        System.out.print("Order id: ");
                        orderService.startPreparing(readNumber());
                        break;
                    case 3:
                        System.out.print("Order id: ");
                        orderService.sendForDelivery(readNumber());
                        break;
                    case 4:
                        System.out.print("Order id: ");
                        orderService.completeDelivery(readNumber());
                        break;
                    case 5:
                        orderService.searchByAddress(readText("Search word: "));
                        break;
                    case 6:
                        addRestaurant();
                        break;
                    case 7:
                        addMenuItem();
                        break;
                    case 8:
                        changeAvailability();
                        break;
                    case 0:
                        loggedIn = false;
                        break;
                    default:
                        System.out.println("Invalid choice");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void selectRestaurant() {
        restaurantService.showAllRestaurants();
        System.out.print("Restaurant id: ");
        selectedRestaurant = restaurantService.getRestaurant(readNumber());
        selectedRestaurant.showMenu();
    }

    private void addToCart() {
        if (selectedRestaurant == null) {
            System.out.println("Select a restaurant first (option 2)");
            return;
        }
        selectedRestaurant.showMenu();
        System.out.print("Item id: ");
        MenuItem item = selectedRestaurant.findMenuItem(readNumber());
        if (item == null) {
            System.out.println("Item not found");
            return;
        }
        System.out.print("Quantity: ");
        cart.addItem(item, readNumber());
        cart.showCart();
    }

    private void applyDiscount() {
        for (Discount d : discounts.values()) {
            System.out.println(d.getDescription());
        }
        Discount discount = discounts.get(readText("Code: ").toUpperCase());
        if (discount == null) {
            System.out.println("Invalid code");
            return;
        }
        cart.applyDiscount(discount);
        cart.showCart();
    }

    private void placeOrder() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty");
            return;
        }
        cart.showCart();
        System.out.println("1. UPI");
        System.out.println("2. Cash");
        System.out.print("Payment method: ");

        Payment payment;
        switch (readNumber()) {
            case 1:
                payment = new UpiPayment(readText("UPI id: "));
                break;
            case 2:
                payment = new CashPayment();
                break;
            default:
                System.out.println("Invalid payment method");
                return;
        }
        orderService.placeOrder(cart, payment);
        cart = new Cart(customer);
    }

    private void addRestaurant() {
        System.out.print("Restaurant id: ");
        int id = readNumber();
        String name = readText("Name: ");
        String city = readText("City: ");
        restaurantService.addRestaurant(new Restaurant(id, name, city));
        System.out.println("Restaurant added");
    }

    private void addMenuItem() {
        System.out.print("Restaurant id: ");
        Restaurant r = restaurantService.getRestaurant(readNumber());
        System.out.print("Item id: ");
        int id = readNumber();
        String name = readText("Item name: ");
        System.out.print("Price: ");
        r.addMenuItem(new MenuItem(id, name, readNumber()));
        System.out.println("Item added");
    }

    private void changeAvailability() {
        System.out.print("Restaurant id: ");
        Restaurant r = restaurantService.getRestaurant(readNumber());
        r.showMenu();
        System.out.print("Item id: ");
        MenuItem item = r.findMenuItem(readNumber());
        if (item == null) {
            System.out.println("Item not found");
            return;
        }
        item.setAvailable(!item.isAvailable());
        item.showDetails();
    }

    private String readText(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    private int readNumber() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a number: ");
            }
        }
    }

    private Address readAddress() {
        System.out.println("Address (type lines, empty line to finish):");
        String text = "";
        String line = sc.nextLine();
        while (!line.isBlank()) {
            text = text + line + "\n";
            line = sc.nextLine();
        }
        if (text.isEmpty()) {
            throw new IllegalArgumentException("Address is required");
        }
        return new Address(text.trim());
    }

    private void loadData() {
        userService.addUser(new Admin(1, "Admin", "9000000001",
                "admin@foodapp.com", "Admin@123"));

        Address home = new Address("""
                12, North Car Street,
                Palayamkottai,
                Tirunelveli - 627002""");
        userService.addUser(new Customer(2, "Prasanth", "9876543210",
                "prasanth@gmail.com", "Prasanth@123", home));

        Restaurant r1 = new Restaurant(1, "Hotel Saravana", "Tirunelveli");
        r1.addMenuItem(new MenuItem(1, "Chicken Biryani", 180));
        r1.addMenuItem(new MenuItem(2, "Parotta", 20));
        Restaurant r2 = new Restaurant(2, "Amma Mess", "Tirunelveli");
        r2.addMenuItem(new MenuItem(1, "Meals", 90));
        restaurantService.addRestaurant(r1);
        restaurantService.addRestaurant(r2);

        orderService.addDeliveryHero(new DeliveryHero(101, "Karthik", "9123456780",
                "karthik@foodapp.com", "Karthik@123", "TN72AB1234"));
        orderService.addDeliveryHero(new DeliveryHero(102, "Suresh", "9988776655",
                "suresh@foodapp.com", "Suresh@123", "TN72CD5678"));

        discounts.put("WELCOME10", new Discount("WELCOME10", 10, 200));
    }
}
