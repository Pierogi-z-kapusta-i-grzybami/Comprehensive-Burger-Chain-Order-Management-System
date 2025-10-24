package org.example.Model.Products;

import org.example.Exceptions.ValidationException;
import org.example.Model.Order;
import org.example.Model.Product;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Toy extends Product implements Serializable {

    private static List<Toy> extent = new ArrayList<>();

    private int serialNumber;


    public Toy(int serialNumber, String name, String description) throws ValidationException {
        super(name, description);
        setSerialNumber(serialNumber);
        Product.topUpPrice(new BigDecimal(15));

        extent.add(this);
    }

    public int getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(int serialNumber) {
        this.serialNumber = serialNumber;
    }

    @Override
    public String toString() {
        return "Toy{" +
                "serialNumber=" + serialNumber +
                "} " + super.toString();
    }
}
