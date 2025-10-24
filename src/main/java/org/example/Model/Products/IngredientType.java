package org.example.Model.Products;

import org.example.Exceptions.ValidationException;
import org.example.Model.Order;
import org.example.Model.Product;

import java.io.*;
import java.math.BigDecimal;
import java.util.*;

public class IngredientType extends Product implements Serializable {

    private static List<IngredientType> extent = new ArrayList<>();
    public static final String EXTENT_FILENAME = "./data/Ingredient.ser";

    private Set<Burger_TO_Ingredient> burgerToIngredientSet = new HashSet<>();




    public IngredientType(String name, String description) throws ValidationException {
        super(name, description);
        extent.add(this);
    }

    public Set<Burger_TO_Ingredient> getBurgerToIngredientSet() {
        return Collections.unmodifiableSet(burgerToIngredientSet);
    }

    public void addToAssociationHash(Burger_TO_Ingredient b) throws ValidationException {
        if (b == null){
            throw new ValidationException("Burger_TO_Ingredient is required");
        }
        if (this.burgerToIngredientSet.contains(b)){
            return;
        }
        if (b.getIngredient() != this){
            throw new ValidationException("Burger_TO_Ingredient is not related");
        }
        this.burgerToIngredientSet.add(b);
    }
    public void removeFromAssociationHash(Burger_TO_Ingredient b){
        if (!this.burgerToIngredientSet.contains(b)){
            return;
        }
        this.burgerToIngredientSet.remove(b);
        b.delete();

        //TO DO  + USUWANIE Z EKSTENSJI
    }
    public static void saveExtent() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(EXTENT_FILENAME))) {
            oos.writeObject(extent);
        }
    }
    public static void loadExtent() throws IOException, ClassNotFoundException {
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(EXTENT_FILENAME))){
            extent = (List<IngredientType>) ois.readObject();
        }
    }

    @Override
    public String toString() {
        return "IngredientType{" +
                "} " + super.toString();
    }
}
