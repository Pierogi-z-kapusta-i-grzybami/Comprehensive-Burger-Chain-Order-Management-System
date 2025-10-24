package org.example.Model;

import org.example.Exceptions.ValidationException;
import org.example.Model.Enums.PersonType;
import org.example.Model.Enums.Status;

import java.io.*;
import java.util.*;

// overlapping - każdy obiekt Person może być dowolną kombinacją dziedziczonych typów
// dziedziczenie dynamiczne - każdy obiekt Person może dowolnie zmieniać swój typ

public class Person implements Serializable, IClient, ICook, IAdministrator {
    public static final String EXTENT_FILENAME = "./data/Person.ser";
    private static List<Person> extent = new ArrayList<>();// getter, add in constructor, save load extent

    private EnumSet<org.example.Model.Enums.PersonType> PersonType; // dyskryminator
    private String name;
    private String surname;
    private String expertiseLevel;
    private String phone;

    // asocjacja z Order
    private Set<Order> orderSet = new HashSet<>();

    public Person(EnumSet<org.example.Model.Enums.PersonType> personType, String name, String surname, String expertiseLevel, String phone) throws ValidationException {
        setPersonType(personType);
        setName(name); // name ustawiam zawsze

        // resztę pól ustawiam warunkowo w zależności od typu Persony
        if (personType.contains(org.example.Model.Enums.PersonType.Administrator)){
            setPhone(phone);
            setSurname(surname);
        }
        if (personType.contains(org.example.Model.Enums.PersonType.Cook)){
            setSurname(surname);
            setExpertiseLevel(expertiseLevel);
        }

        extent.add(this);
    }

    public Set<Order> getOrderSet() {
        return Collections.unmodifiableSet(orderSet);
    }

    public EnumSet<org.example.Model.Enums.PersonType> getPersonType() {
        return PersonType;
    }

    public void setPersonType(EnumSet<org.example.Model.Enums.PersonType> personType) {
        PersonType = personType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) throws ValidationException {
       if (PersonType.contains(org.example.Model.Enums.PersonType.Administrator) || (PersonType.contains(org.example.Model.Enums.PersonType.Cook))){
           this.surname = surname;
       } else throw new ValidationException("Surname does not apply to clients");
    }

    public String getExpertiseLevel() {
        return expertiseLevel;
    }

    public void setExpertiseLevel(String expertiseLevel) throws ValidationException {
        if (PersonType.contains(org.example.Model.Enums.PersonType.Cook)){
            this.expertiseLevel = expertiseLevel;
        }else throw new ValidationException("Expertise Level only applies to Cooks");
    }

    public String getPhone() {
        return phone;
    }
    @Override
    public void setPhone(String phone) throws ValidationException {
        if (PersonType.contains(org.example.Model.Enums.PersonType.Administrator)){
            this.phone = phone;
        }else throw new ValidationException("Phone only applies to Admins");
    }
    public void becomeClient() throws ValidationException {
        this.phone = null;
        this.surname = null;
        this.expertiseLevel = null;

        this.PersonType.clear();
        PersonType.add(org.example.Model.Enums.PersonType.Client);
    }
    public void becomeCook(String surname, String expertiseLevel) throws ValidationException {
       this.surname = surname;
        this.expertiseLevel = expertiseLevel;
        this.phone = null;

        this.PersonType.clear();
        PersonType.add(org.example.Model.Enums.PersonType.Cook);
    }
    public void becomeAdmin(String surname, String phone) throws ValidationException {
        this.phone = phone;
        this.surname = surname;
        this.expertiseLevel = null;

        this.PersonType.clear();
        PersonType.add(org.example.Model.Enums.PersonType.Administrator);
    }
    @Override
    public void completeOrder(Order order) throws ValidationException {
        if (PersonType.contains(org.example.Model.Enums.PersonType.Cook)){
            order.setStatus(Status.READY_TO_COLLECT);

        }else throw new ValidationException("Only cooks can complete orders");
    }

    @Override
    public void takeOrder(Order order) throws ValidationException {
        if (PersonType.contains(org.example.Model.Enums.PersonType.Client)){
            order.setStatus(Status.FINISHED);

        }else throw new ValidationException("Only Clients can take orders");
    }

    @Override
    public void archiveOrder(Order order) throws ValidationException {
        if (PersonType.contains(org.example.Model.Enums.PersonType.Administrator)){
            System.out.println("jestem adminem teraz");
           order.setStatus(Status.ARCHIVED);

        }else throw new ValidationException("Only admins can archive orders");
    }

    public static void saveExtent() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(EXTENT_FILENAME))) {
            oos.writeObject(extent);
        }
    }
    public static void loadExtent() throws IOException, ClassNotFoundException {
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(EXTENT_FILENAME))){
            extent = (List<Person>) ois.readObject();
        }
    }

    public static List<Person> getExtent() {
        return Collections.unmodifiableList(extent);
    }

    // metody do dodawania i usuwania Personów z kolekcji do asocjacji
    public void addOrderToSet(Order order) throws ValidationException {
        if (order == null){
            throw new ValidationException("order is required");
        }
        //warunek stopu, jeśli asocjacja już istnieje
        if (this.orderSet.contains(order)){
            return;
        }
        // ustawienie referencji + zwrotnej
        this.orderSet.add(order);
        order.setPerson(this);
    }
    public void removeOrderFromSet(Order order) throws ValidationException {
        if (!this.orderSet.contains(order)){ return; }

        this.orderSet.remove(order);
        order.setPerson(null);
    }

    @Override
    public String toString() {
        return "Person{" +
                "PersonType=" + PersonType +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", expertiseLevel='" + expertiseLevel + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}
