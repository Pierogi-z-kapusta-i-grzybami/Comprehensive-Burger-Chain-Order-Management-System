package org.example.Model.Products;

import org.example.Exceptions.ValidationException;
import org.example.Model.Order;
import org.example.Model.Product;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Side extends Product implements Serializable {

    private static List<Side> extent = new ArrayList<>();

    private boolean isSeasonal;

    public Side(boolean isSeasonal, String name, String description) throws ValidationException {
        super(name, description);
        setSeasonal(isSeasonal);
        Product.topUpKcal(200);
        Product.topUpPrice(new BigDecimal(15));

        extent.add(this);
    }

    public boolean isSeasonal() {
        return isSeasonal;
    }

    public void setSeasonal(boolean seasonal) {
        isSeasonal = seasonal;
    }

    @Override
    public String toString() {
        return "Side{" +
                "isSeasonal=" + isSeasonal +
                "} " + super.toString();
    }
}
