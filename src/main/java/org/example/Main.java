package org.example;

import org.example.Exceptions.ValidationException;
import org.example.Model.*;
import org.example.Model.Enums.*;
import org.example.Model.Products.*;

import java.io.IOException;
import java.util.EnumSet;
import java.util.Set;

import static org.example.Model.Products.BasicBurger.loadExtent;
import static org.example.Model.Products.BasicBurger.saveExtent;

public class Main {
    public static void main(String[] args) throws ValidationException, IOException, ClassNotFoundException {

        // Persons
        Person kazdy = new Person(EnumSet.of(PersonType.Administrator,PersonType.Cook,PersonType.Client),"Jakub","konieczny","senior","997");
        Person klient1 = new Person(EnumSet.of(PersonType.Client),"Klient1",null,null,null);
        Person klient2 = new Person(EnumSet.of(PersonType.Client),"Klient2",null,null,null);

        Person kucharz1 = new Person(EnumSet.of(PersonType.Cook),"Kuba", "kucharzyna","senior",null);
        Person admin1 = new Person(EnumSet.of(PersonType.Administrator),"Admin","kuba","seniorek",null);


        // test overlapping i dynamic

        //klient1.archiveOrder(null);
//        System.out.println(klient1.toString());
//        klient1.becomeAdmin("teraz jestem adminem","112");
//        System.out.println(klient1.toString());
//        klient1.archiveOrder(null);

        // Restaurants
        Restaurant restaurant1 = new Restaurant("McDollar", "Kolska 5", null);
        Restaurant restaurant2 = new Restaurant("JFK", "Marszałkowska 3", "notatka");
        Restaurant restaurant3 = new Restaurant("Bąbel King", "Koszykowa 13", null);



        // Products
        Product fantaS = new Drink(Size.S,true,"Fanta","Napój gazowany");
        Product SpriteM = new Drink(Size.M,false,"Sprite","Napój gazowany");
        Product cocacolaL = new Drink(Size.L,false,"Coca-Cola","Napój gazowany");

        Product zabawka1 = new Toy(1,"zabawka1","opis zabawki");
        Product zabawka2 = new Toy(2,"zabawka2","opis zabawki 2");

        Product frytkiZakrecone = new Side(true,"kręcone frytki","pyszne zakręcone frytki");
        Product frytki = new Side(false,"frytki","frytki jak frytki");
        Product onionRings = new Side(false,"Onion Rings","krążki cebulowe");


        // Ingredients
        Product kotlet = new Meaty("kotlet","kotlet z mięsa wołowego");
        Product kurczak = new Meaty("Kurczak", "kotlet z kurczaka");
        Product bacon = new Meaty("Bacon", "Crispy Bacon");

        Product pomidor = new Vege("pomidor", "plasterki pomidora");
        Product ogórek = new Vege("ogórek", "plasterki ogórka");
        Product cebula = new Vege("cebula", "plasterki cebuli");
        Product oliwki = new Vege("oliwki", "krojone oliwki");
        Product halapeno = new Vege("halapeno", "plasterki halapeno");
        Product ser1 = new Vege("Chedar", "Ser Chedar");
        Product ser2 = new Vege("Swiss", "Ser Szwedzki");
        Product ser3 = new Vege("Oscypek", "Ser Oscypek");


        // Burgers
        BasicBurger classicBurger = new BasicBurger("ketchup","Beef","Clasic Burger", "Klasyczny burger");
        BasicBurger vegeBurger = new BasicBurger("spicy mayo","Vege","Vege Burger", "Burger przeznaczony dla Vegetarian");
        BasicBurger chickenBurger = new BasicBurger("mustard","Chicken","Chicken Burger", "Burger z Kurczakiem z głębokiego oleju");


        //// Clasic Burger skład
        Burger_TO_Ingredient i1 = new Burger_TO_Ingredient(1,classicBurger, (IngredientType) ogórek);
        Burger_TO_Ingredient i2 = new Burger_TO_Ingredient(1,classicBurger, (IngredientType) pomidor);
        Burger_TO_Ingredient i3 = new Burger_TO_Ingredient(1,classicBurger, (IngredientType) ser1);

        //// Vege Burger skład
        Burger_TO_Ingredient i4 = new Burger_TO_Ingredient(1,vegeBurger, (IngredientType) oliwki);
        Burger_TO_Ingredient i5 = new Burger_TO_Ingredient(1,vegeBurger, (IngredientType) pomidor);
        Burger_TO_Ingredient i6 = new Burger_TO_Ingredient(1,vegeBurger, (IngredientType) ser2);

        //// Kurczak Burger skład
        Burger_TO_Ingredient i7 = new Burger_TO_Ingredient(1,chickenBurger, (IngredientType) cebula);
        Burger_TO_Ingredient i8 = new Burger_TO_Ingredient(1,chickenBurger, (IngredientType) halapeno);
        Burger_TO_Ingredient i9 = new Burger_TO_Ingredient(1,chickenBurger, (IngredientType) ser3);

        //Orders
        Order order1 = new Order(true, Set.of(classicBurger,fantaS,zabawka1,frytkiZakrecone),klient1,restaurant1);
        Order order2 = new Order(false, Set.of(vegeBurger),klient2,restaurant2);
        Order order3 = new Order(false, Set.of(frytkiZakrecone),klient1,restaurant3);
        Order order4 = new Order(true, Set.of(classicBurger,onionRings),klient2,restaurant1);

        kucharz1.completeOrder(order1);


        chickenBurger.makeFit();
        System.out.println("kcal " + Product.getKcal());
        System.out.println("price " + Product.getPrice());



        Restaurant.printRestaurantList();

        System.out.println("...///...///...///...///...\n");

        restaurant1.printOrders();
        restaurant2.printOrders();
        restaurant3.printOrders();

        System.out.println("...///...///...///...///...\n");

        order1.printProducts();
        order4.printProducts();

        System.out.println("...///...///...///...///...\n");

        Object[][] restaurantData = Restaurant.getRestaurantListForTable();
        System.out.println("...///...///...///...///...\n");

        Object[][] orderData = restaurant1.getOrdersForTable();
        System.out.println("...///...///...///...///...\n");

        Object[][] productData = order1.getProductsForTable();




        //EXTENT save
        BasicBurger.saveExtent();
        Toy.saveExtent();
        Vege.saveExtent();
        Side.saveExtent();
        Meaty.saveExtent();
        Drink.saveExtent();
        Product.saveExtent();
        Burger_TO_Ingredient.saveExtent();
        IngredientType.saveExtent();
        Order.saveExtent();
        Bill.saveExtent();
        Restaurant.saveExtent();
        Person.saveExtent();

        //EXTENT load
        BasicBurger.loadExtent();
        Toy.loadExtent();
        Vege.loadExtent();
        Side.loadExtent();
        Meaty.loadExtent();
        Drink.loadExtent();
        Product.loadExtent();
        Burger_TO_Ingredient.loadExtent();
        IngredientType.loadExtent();
        Order.loadExtent();
        Bill.loadExtent();
        Restaurant.loadExtent();
        Person.loadExtent();


//        System.out.println("all orders");
//
//        for (Order i :Order.getExtent()){
//            System.out.println(i.toString());
//        }
    }
}