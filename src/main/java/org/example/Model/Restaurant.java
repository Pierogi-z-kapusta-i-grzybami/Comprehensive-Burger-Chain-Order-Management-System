package org.example.Model;

import org.example.Exceptions.ValidationException;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class Restaurant implements Serializable{
    private static List<Restaurant> extent = new ArrayList<>();// getter, add in constructor, save load extent
    public static final String EXTENT_FILENAME = "./data/Restaurant.ser";

    private String name;
    private String adress;
    private String adminNote; // opcjonalny

    // asocjacja z Order
    private HashSet<Order> orders = new HashSet<>();

    public Restaurant(String name, String adress, String adminNote) {
        setAdress(adress);
        setName(name);
        setAdminNote(adminNote);

        extent.add(this);
    }

    public List<Order> getOrders() {
        return new ArrayList<>(orders);
    }

    public void printOrders() {
        List<Order> orderList = getOrders();
        if (orderList.isEmpty()) {
            System.out.println("No orders for restaurant: " + this.name);
        } else {
            System.out.println("Orders for restaurant: " + this.name);
            for (Order order : orderList) {
                System.out.println(order);
            }
        }
    }

    public static void printRestaurantList() {
        if (extent.isEmpty()) {
            System.out.println("No restaurants available.");
        } else {
            System.out.println("List of Restaurants:");
            for (Restaurant restaurant : extent) {
                System.out.println("Name: " + restaurant.getName() + ", Address: " + restaurant.getAdress());
                if (restaurant.getAdminNote() != null) {
                    System.out.println("Admin Note: " + restaurant.getAdminNote());
                }
                System.out.println();
            }
        }
    }

    public static Object[][] getRestaurantListForTable() {
        List<Restaurant> restaurantList = getExtent();
        Object[][] data = new Object[restaurantList.size()][3];


        // Print headers to the console
        System.out.printf("%-20s %-30s %-20s%n", "Name", "Address", "Note");
        System.out.println("-------------------------------------------------------------------");


        for (int i = 0; i < restaurantList.size(); i++) {
            Restaurant restaurant = restaurantList.get(i);
            data[i][0] = restaurant.getName();    // Column 1: Name
            data[i][1] = restaurant.getAdress();  // Column 2: Address
            data[i][2] = restaurant.getAdminNote(); // Column 3: Note


            // Print each restaurant's data to the console
            System.out.printf("%-20s %-30s %-20s%n",
                    restaurant.getName(),
                    restaurant.getAdress(),
                    restaurant.getAdminNote() == null ? "N/A" : restaurant.getAdminNote());

        }

        return data;
    }


    public Object[][] getOrdersForTable() {
        List<Order> orderList = getOrders();
        Object[][] data = new Object[orderList.size()][3];

        // Print headers to the console
        System.out.printf("%-15s %-20s %-20s%n", "Order Number", "To Go", "Status");
        System.out.println("----------------------------------------------------------");

        for (int i = 0; i < orderList.size(); i++) {
            Order order = orderList.get(i);
            data[i][0] = order.getOrderNumber();    // Column 1: Order Number
            data[i][1] = order.getToGo() ? "Yes" : "No";  // Column 2: To Go
            data[i][2] = order.getStatus();  // Column 3: Status

            // Print each order's data to the console
            System.out.printf("%-15d %-20s %-20s%n",
                    order.getOrderNumber(),
                    order.getToGo() ? "Yes" : "No",
                    order.getStatus());
        }

        return data;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAdress() {
        return adress;
    }

    public void setAdress(String adress) {
        this.adress = adress;
    }

    public String getAdminNote() {
        return adminNote;
    }

    public void setAdminNote(String adminNote) {
        this.adminNote = adminNote;
    }

    public static void saveExtent() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(EXTENT_FILENAME))) {
            oos.writeObject(extent);
        }
    }
    public static void loadExtent() throws IOException, ClassNotFoundException {
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(EXTENT_FILENAME))){
            extent = (List<Restaurant>) ois.readObject();
        }
    }
    public static List<Restaurant> getExtent() {
        return Collections.unmodifiableList(extent);
    }

    public void addOrder(Order order) throws ValidationException {
        if (order == null){
            throw new ValidationException("Product is required");
        }
        // sprawdzam czy asocjacja już istnieje, warunek stopu
        if (this.orders.contains(order)){
            return;
        }
        this.orders.add(order);
        order.setRestaurant(this);
    }
    public void removeOrder(Order order) throws ValidationException {
        if (!this.orders.contains(order)){
            return;
        }
        this.orders.remove(order);
        order.setRestaurant(null);
    }
}
