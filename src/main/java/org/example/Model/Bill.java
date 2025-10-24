package org.example.Model;

import org.example.Exceptions.ValidationException;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Bill {
    private LocalDate date;

    public static final String EXTENT_FILENAME = "./data/Bill.ser";
    private static List<Bill> extent = new ArrayList<>();



    private Order owner;  // referencja do całości

        //todo ATRYBUTY DO DODANIA

    // productList;
    // totalPrice
    // totalKcal


    public Bill(LocalDate date, Order owner) throws ValidationException {
        this.date = date;
        setOwner(owner);

        extent.add(this);
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Order getOwner() {
        return owner;
    }

    // private, bo ustawienie całości dostępne tylko w konstruktorze, jako że część nie może być współdzielona
    private void setOwner(Order owner) throws ValidationException {
        if (owner == null){
            throw new ValidationException("owner order is required."); // nie można stworzyć części bez całości
        }
        this.owner = owner;
        owner.setBillPart(this);
    }
    public static void saveExtent() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(EXTENT_FILENAME))) {
            oos.writeObject(extent);
        }
    }
    public static void loadExtent() throws IOException, ClassNotFoundException {
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(EXTENT_FILENAME))){
            extent = (List<Bill>) ois.readObject();
        }
    }

    public static List<Bill> getExtent() {
        return Collections.unmodifiableList(extent);
    }


    // Usinięcie referencji zwrotnej
    public void removeOwnerFromPart(){
        if (this.owner != null){
            Order tmp = this.owner;
            this.owner = null;
            tmp.removeBillPart(this);

            extent.remove(this);
        }

        this.owner = null;
    }
}
