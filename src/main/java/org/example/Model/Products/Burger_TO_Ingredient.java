package org.example.Model.Products;

import org.example.Exceptions.ValidationException;
import org.example.Model.Product;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Burger_TO_Ingredient implements Serializable {
    private static List<Burger_TO_Ingredient> extent = new ArrayList<>();
    public static final String EXTENT_FILENAME = "./data/Burger_TO_Ingredient.ser";

    private int amount;

    private BasicBurger burger;
    private IngredientType ingredient;

    public Burger_TO_Ingredient(int amount, BasicBurger burger, IngredientType ingredient) throws ValidationException {
        setAmount(amount);
        setBurger(burger);
        setIngredient(ingredient);

        extent.add(this);
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public BasicBurger getBurger() {
        return burger;
    }

    public void setBurger(BasicBurger burger) throws ValidationException {
        if (burger == null){
            throw new ValidationException("burger is required");
        }
        this.burger = burger;
        burger.addToAssociationHash(this);
    }

    public IngredientType getIngredient() {
        return ingredient;
    }

    public void setIngredient(IngredientType ingredient) throws ValidationException {
        if (ingredient == null){
            throw new ValidationException("ingredient is required");
        }
        this.ingredient = ingredient;
        ingredient.addToAssociationHash(this);
    }
    public void delete(){ // usuniecie asocjacji

        if (this.burger != null){
            BasicBurger tmp = this.burger;
            this.burger = null;
            tmp.removeFromAssociationHash(this);
        }
        if (this.ingredient != null){
            IngredientType tmp = this.ingredient;
            this.ingredient= null;
            tmp.removeFromAssociationHash(this);
        }
        extent.remove(this);
    }
    public static void saveExtent() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(EXTENT_FILENAME))) {
            oos.writeObject(extent);
        }
    }
    public static void loadExtent() throws IOException, ClassNotFoundException {
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(EXTENT_FILENAME))){
            extent = (List<Burger_TO_Ingredient>) ois.readObject();
        }
    }


    @Override
    public String toString() {
        return "Burger_TO_Ingredient{" +
                "amount=" + amount +
                ", burger=" + burger.getName() +
                ", ingredient=" + ingredient.getName() +
                '}';
    }
}