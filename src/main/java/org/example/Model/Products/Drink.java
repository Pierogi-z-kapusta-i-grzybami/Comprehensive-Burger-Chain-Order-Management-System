package org.example.Model.Products;

import org.example.Exceptions.ValidationException;
import org.example.Model.Enums.Size;
import org.example.Model.Order;
import org.example.Model.Product;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Drink extends Product implements Serializable {
    private static List<Drink> extent = new ArrayList<>();

    private Size size;
    private boolean withIce;


    public Drink(Size size, boolean withIce, String name, String description) throws ValidationException {
        super(name, description);
        setSize(size);
        setWithIce(withIce);
        switch (size){
            case S ->{
                Product.topUpKcal(20);
                Product.topUpPrice(new BigDecimal(5));
            }
            case M ->{
                Product.topUpKcal(50);
                Product.topUpPrice(new BigDecimal(7));
            }
            case L ->{
                Product.topUpKcal(100);
                Product.topUpPrice(new BigDecimal(10));
            }
        }


        extent.add(this);
    }


    public Size getSize() {
        return size;
    }

    public void setSize(Size size) {
        this.size = size;
    }

    public boolean isWithIce() {
        return withIce;
    }

    public void setWithIce(boolean withIce) {
        this.withIce = withIce;
    }

    @Override
    public String toString() {
        return "Drink{" +
                "size=" + size +
                ", withIce=" + withIce +
                "} " + super.toString();
    }
}
