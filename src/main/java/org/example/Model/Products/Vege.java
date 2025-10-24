package org.example.Model.Products;

import org.example.Exceptions.ValidationException;
import org.example.Model.Product;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Vege extends IngredientType implements Serializable {
    private static List<Vege> extent = new ArrayList<>();


    public Vege(String name, String description) throws ValidationException {
        super(name, description);
        Product.topUpKcal(50);
        Product.topUpPrice(new BigDecimal(5));

        extent.add(this);
    }

}
