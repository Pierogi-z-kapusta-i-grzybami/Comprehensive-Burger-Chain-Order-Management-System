package org.example.Model.Products;

import org.example.Exceptions.ValidationException;
import org.example.Model.Product;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Meaty extends IngredientType implements Serializable {
    private static List<Meaty> extent = new ArrayList<>();

    public Meaty(String name, String description) throws ValidationException {
        super(name, description);
        Product.topUpKcal(200);
        Product.topUpPrice(new BigDecimal(10));


        extent.add(this);
    }

}
