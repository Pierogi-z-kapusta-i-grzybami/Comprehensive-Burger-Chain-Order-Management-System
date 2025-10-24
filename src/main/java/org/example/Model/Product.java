package org.example.Model;

import org.example.Exceptions.ValidationException;

import java.io.*;
import java.math.BigDecimal;
import java.util.*;

public abstract class Product implements Serializable {
    private static List<Product> extent = new ArrayList<>();// getter, add in constructor, save load extent
    public static final String EXTENT_FILENAME = "./data/Product.ser";

    private String name;
    private String description;
    public static int kcal = 0;
    public static BigDecimal price = new BigDecimal(0);

    // Asocjacja z order
    private Order order;

    public Product(String name, String description) throws ValidationException {
        setName(name);
        setDescription(description);
        setPrice(price);

        //setOrder(order);

        extent.add(this);
    }
    public static BigDecimal getPrice() {
        return price;
    }

    public Order getOrder() {
        return order;
    }

//    public void setOrder(Order order) {
//        this.order = order;
//    }
    public static int getKcal(){
//            int sum = 0;
//            for (Product i: extent){
//                System.out.println(i.kcal);
//                sum += i.kcal;
//            }
//            return sum;
        return kcal;
    }
    public static void topUpKcal(int x){
        //System.out.println("było " +kcal);
        kcal += x;
        //System.out.println("jest " +kcal);
    }
    public static void topUpPrice(BigDecimal p){
        //System.out.println("było $" +price);
        price = price.add(p);
        //System.out.println("jest $" +price);
    }

    public static void saveExtent() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(EXTENT_FILENAME))) {
            oos.writeObject(extent);
        }
    }
    public static void loadExtent() throws IOException, ClassNotFoundException {
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(EXTENT_FILENAME))){
            extent = (List<Product>) ois.readObject();
        }
    }

    public static List<Product> getExtent() {
        return extent;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }



    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setOrder(Order o) throws ValidationException {
        if (this.order == o) {
            return;
        }

        if (this.order == null && o != null) {
            this.order = o;
            o.addProduct(this);

        } else if (this.order != null && o == null) {
            Order tmp = this.order;
            this.order = null;
            tmp.removeProduct(this);

        } else if (this.order != null && o != null) {
            Order tmp = this.order;
            this.order = null;
            tmp.removeProduct(this);

            this.order = o;
            order.addProduct(this);
        }
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", order=" + order +
                '}';
    }
}
