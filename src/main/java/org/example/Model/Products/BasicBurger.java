package org.example.Model.Products;

import org.example.Exceptions.ValidationException;
import org.example.Model.Order;
import org.example.Model.Product;

import java.io.*;
import java.math.BigDecimal;
import java.util.*;

public class BasicBurger extends Product implements Serializable {
    public static final String EXTENT_FILENAME = "./data/BasicBurger.ser";
    private static List<BasicBurger> extent = new ArrayList<>();// getter, add in constructor, save load extent


    private String sauce;
    private String patty;

    private Set<Burger_TO_Ingredient> burgerToIngredientSet = new HashSet<>();



    public BasicBurger(String sauce, String patty, String name, String description) throws ValidationException {
        super(name, description);
        setPatty(patty);
        setSauce(sauce);

        Product.topUpKcal(1200);
        Product.topUpPrice(new BigDecimal(35));


        extent.add(this);
    }

    public void makeFit(){
         Product.kcal -= 100;
    }

    public static List<Product> getExtent() {
        return Collections.unmodifiableList(extent);
    }

    public String getSauce() {
        return sauce;
    }

    public void setSauce(String sauce) {
        this.sauce = sauce;
    }

    public String getPatty() {
        return patty;
    }

    public void setPatty(String patty) {
        this.patty = patty;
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
        if (b.getBurger() != this){
            throw new ValidationException("Burger_TO_Ingredient is not related");
        }
        this.burgerToIngredientSet.add(b);
    }
    public void removeFromAssociationHash(Burger_TO_Ingredient p){
        if (!this.burgerToIngredientSet.contains(p)){
            return;
        }
        this.burgerToIngredientSet.remove(p);
        p.delete();

        //TO DO  + USUWANIE Z EKSTENSJI
    }

    public static void saveExtent() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(EXTENT_FILENAME))) {
            oos.writeObject(extent);
        }
    }
    public static void loadExtent() throws IOException, ClassNotFoundException {
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(EXTENT_FILENAME))){
            extent = (List<BasicBurger>) ois.readObject();
        }
    }

    @Override
    public String toString() {
        return "BasicBurger{" +
                "sauce='" + sauce + '\'' +
                ", patty='" + patty + '\'' +
                ", burgerToIngredientSet=" + burgerToIngredientSet +
                "} " + super.toString();
    }
}
