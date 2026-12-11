package com.foodapp.main;

import java.util.Scanner;

import com.foodapp.model.Cart;
import com.foodapp.model.Customer;
import com.foodapp.model.DeliveryPartner;
import com.foodapp.model.MenuItem;
import com.foodapp.model.Restaurant;
import com.foodapp.payment.CashPayment;
import com.foodapp.payment.Payment;
import com.foodapp.payment.UpiPayment;
import com.foodapp.service.OrderService;
import com.foodapp.service.RestaurantService;

public class FoodApp {

    private Scanner sc = new Scanner(System.in);
    private RestaurantService restaurantService = new RestaurantService();
    private OrderService orderService = new OrderService();

    private Customer customer;
    private Cart cart;
    private Restaurant selectedRestaurant;

    public void StartProgram() {
        loadData();

        System.out.println("Welcome to FoodApp, " + customer.getName() + "!");

        boolean running = true;

        while (running) {
            showMenu();
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                restaurantService.showAllRestaurants();
            } else if (choice == 2) {
                selectRestaurant();
            } else if (choice == 3) {
                addToCart();
            } else if (choice == 4) {
                cart.showCart();
            } else if (choice == 5) {
                placeOrder();
            } else if (choice == 6) {
                orderService.showAllOrders();
            } else if (choice == 7) {
                cancelOrder();
            } else if (choice == 8) {
                adminPanel();
            } else if (choice == 0) {
                running = false;
                System.out.println("Thank you for using FoodApp!");
            } else {
                System.out.println("Invalid choice");
            }
        }
    }

    private void showMenu() {
        System.out.println();
        System.out.println("===== FoodApp =====");
        System.out.println("1. View restaurants");
        System.out.println("2. Select restaurant");
        System.out.println("3. Add item to cart");
        System.out.println("4. View cart");
        System.out.println("5. Place order");
        System.out.println("6. My orders");
        System.out.println("7. Cancel order");
        System.out.println("8. Admin panel");
        System.out.println("0. Exit");
    }

    private void selectRestaurant() {
        restaurantService.showAllRestaurants();

        System.out.print("Enter restaurant id: ");
        int id = sc.nextInt(); // 1

        Restaurant restaurant = restaurantService.getRestaurant(id);

        if (restaurant == null) {
            System.out.println("Restaurant not found");
        } else {
            selectedRestaurant = restaurant;
            selectedRestaurant.showMenu();
        }
    }

    private void addToCart() {
        if (selectedRestaurant == null) {
            System.out.println("Select a restaurant first (option 2)");
            return;
        }

        selectedRestaurant.showMenu();

        System.out.print("Enter item id: ");
        int itemId = sc.nextInt();

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero");
            return;
        }

        MenuItem selectedItem = null;

        for (MenuItem item : selectedRestaurant.getMenu()) {
            if (item.getId() == itemId) {
                selectedItem = item;
                break;
            }
        }

        if (selectedItem == null) {
            System.out.println("Item not found");
        } else if (!selectedItem.isAvailable()) {
            System.out.println("Item is currently unavailable");
        } else {
            cart.addItem(selectedItem, quantity);
            cart.showCart();
        }
    }

    private void placeOrder() {
        if (cart.getItems().size() == 0) {
            System.out.println("Cart is empty");
            return;
        }

        cart.showCart();

        System.out.println("1. UPI");
        System.out.println("2. Cash");
        System.out.print("Choose payment method: ");
        int method = sc.nextInt();

        Payment payment;

        if (method == 1) {
            System.out.print("Enter UPI id: ");
            String upiId = sc.next();
            payment = new UpiPayment(upiId);
        } else if (method == 2) {
            payment = new CashPayment();
        } else {
            System.out.println("Invalid payment method");
            return;
        }

        orderService.placeOrder(cart, payment);
        cart = new Cart(customer);
    }

    private void cancelOrder() {
        System.out.print("Enter order id to cancel: ");
        int orderId = sc.nextInt();

        if (orderService.getOrder(orderId) == null) {
            System.out.println("Order not found");
        } else {
            orderService.cancelOrder(orderId);
        }
    }

    private void adminPanel() {
        orderService.showAllOrders();

        System.out.println("1. Start preparing");
        System.out.println("2. Send for delivery");
        System.out.println("3. Complete delivery");
        System.out.print("Choose action: ");
        int action = sc.nextInt();

        System.out.print("Enter order id: ");
        int orderId = sc.nextInt();

        if (orderService.getOrder(orderId) == null) {
            System.out.println("Order not found");
        } else if (action == 1) {
            orderService.startPreparing(orderId);
        } else if (action == 2) {
            orderService.sendForDelivery(orderId);
        } else if (action == 3) {
            orderService.completeDelivery(orderId);
        } else {
            System.out.println("Invalid action");
        }
    }

    private void loadData() {
        customer = new Customer(1, "Prasanth", "9876543210", "Tirunelveli");// // change to dynamic
        cart = new Cart(customer);

        Restaurant restaurant1 = new Restaurant(1, "Hotel Saravana", "Tirunelveli");

        restaurant1.addMenuItem(new MenuItem(1, "Chicken Biryani", 180));
        restaurant1.addMenuItem(new MenuItem(2, "Parotta", 20));
        restaurant1.addMenuItem(new MenuItem(3, "Dosa", 60));

        Restaurant restaurant2 = new Restaurant(2, "Amma Mess", "Tirunelveli");

        restaurant2.addMenuItem(new MenuItem(1, "Meals", 90));
        restaurant2.addMenuItem(new MenuItem(2, "Idli", 10));

        restaurantService.addRestaurant(restaurant1);
        restaurantService.addRestaurant(restaurant2);

        orderService.addDeliveryPartner(new DeliveryPartner(101, "Karthik", "9123456780", "TN72AB1234"));
        orderService.addDeliveryPartner(new DeliveryPartner(102, "Suresh", "9988776655", "TN72CD5678"));
    }
}
