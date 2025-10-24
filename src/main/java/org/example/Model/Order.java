package org.example.Model;

import org.example.Exceptions.ValidationException;
import org.example.Model.Enums.Status;

import java.io.*;
import java.util.*;

import static org.example.Model.Product.kcal;

public class Order implements Serializable {

    private static List<Order> extent = new ArrayList<>();
    public static final String EXTENT_FILENAME = "./data/Order.ser";

    private static int lastOrderNumber = 0;
    private int orderNumber;
    private Status status;

    private Boolean toGo;

    // asocjacja z Person
    private Person person;

    // asocjacja z Product
    private Set<Product> productSet = new HashSet<>();

    // asocjacja z restaurant
    private Restaurant restaurant;

//    private Cook kucharz;
//    private Person klient;

    // Kompozycja
    public Bill billPart; // Referencja do części



    public Order(Boolean toGo, Set<Product> productSet, Person person, Restaurant restaurant) throws ValidationException {
        setOrderNumber();
        setStatus(Status.PREPARING);
        setToGo(toGo);
        this.productSet = productSet;

        setPerson(person);
        setRestaurant(restaurant);

        extent.add(this);
    }

    public void setRestaurant(Restaurant r) throws ValidationException {
        if (this.restaurant == r) return;

        if (this.restaurant == null && r != null) {
            this.restaurant = r;
            r.addOrder(this);

        } else if (this.restaurant != null && r == null) {
            Restaurant tmp = this.restaurant;
            this.restaurant = null;
            tmp.removeOrder(this);

        } else if (this.restaurant != null && r != null) {
            Restaurant tmp = this.restaurant;
            this.restaurant = null;
            tmp.removeOrder(this);

            this.restaurant = r;
            restaurant.addOrder(this);
        }
    }

    public static List<Order> getExtent() {
        return extent;
    }

    public static void saveExtent() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(EXTENT_FILENAME))) {
            oos.writeObject(extent);
        }
    }
    public static void loadExtent() throws IOException, ClassNotFoundException {
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(EXTENT_FILENAME))){
            extent = (List<Order>) ois.readObject();
        }
    }

    public int getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber() {
        this.orderNumber = ++lastOrderNumber;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public int getKcal() {
        return kcal;
    }


    public Boolean getToGo() {
        return toGo;
    }

    public void setToGo(Boolean toGo) {
        this.toGo = toGo;
    }

    public Set<Product> getProductSet() {
        return Collections.unmodifiableSet(productSet);
    }

    public void addProduct(Product p) throws ValidationException {
        if (p == null){
            throw new ValidationException("Product is required");
        }
        // sprawdzam czy asocjacja już istnieje, warunek stopu
        if (this.productSet.contains(p)){
            return;
        }
        this.productSet.add(p);
        p.setOrder(this);


    }
    public void removeProduct(Product p) throws ValidationException {
        if (!this.productSet.contains(p)){
            return;
        }
        this.productSet.remove(p);
        p.setOrder(null);
    }


    public void setBillPart(Bill billPart) throws ValidationException {
        if(billPart == null){ throw new ValidationException("billPart cant be null");}

        // sprawdzenie wymagania Kompozycji czy część nie może być współdzielona
        if (billPart.getOwner() != this){
            throw new ValidationException("BillPart is not related to this Order");
        }

        this.billPart = billPart;

    }

    public Person getPerson() {
        return person;
    }

    // uniwersalna metoda do asocjacji 3 warianty
    public void setPerson(Person person) throws ValidationException {
        if (this.person == person){
            return;
        }
        if (this.person == null && person != null) {
            this.person = person;
            person.addOrderToSet(this);

        } else if (this.person != null && person == null) {
            Person tmp = this.person;
            this.person = null;
            tmp.removeOrderFromSet(this);

        } else if (this.person != null && person != null) {
            Person tmp = this.person;
            this.person = null;
            tmp.removeOrderFromSet(this);

            this.person = person;
            person.addOrderToSet(this);
        }

    }
    public void removeBillPart(Bill billPart){
        this.billPart = null;
        billPart.removeOwnerFromPart();
    }

    // Usuwanie Całości (order) usuwa również część (billPart)
    public void deleteOrder(){
        Bill tmp = this.billPart;
        this.billPart = null;
        tmp.removeOwnerFromPart();
        extent.remove(this);
    }

    public void printProducts() {
        if (productSet.isEmpty()) {
            System.out.println("No products in this order.");
        } else {
            System.out.println("Products in Order #" + orderNumber + ":");
            for (Product product : productSet) {
                System.out.println(product);
            }
        }
    }

    public Object[][] getProductsForTable() {
        Set<Product> productSet = getProductSet();
        Object[][] data = new Object[productSet.size()][2];

        // Print headers to the console
        System.out.printf("%-20s %-30s%n", "Product Name", "Description");
        System.out.println("----------------------------------------------");

        int i = 0;
        for (Product product : productSet) {
            data[i][0] = product.getName();        // Column 1: Product Name
            data[i][1] = product.getDescription(); // Column 2: Description

            // Print each product's data to the console
            System.out.printf("%-20s %-30s%n",
                    product.getName(),
                    product.getDescription());
            i++;
        }

        return data;
    }


    @Override
    public String toString() {
        return "Order{" +
                "orderNumber=" + orderNumber +
                ", status=" + status +
                ", toGo=" + toGo +
                ", person=" + person +
                ", productSet=" + productSet +
                ", restaurant=" + restaurant +
                ", billPart=" + billPart +
                '}';
    }
}

