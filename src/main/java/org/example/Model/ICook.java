package org.example.Model;

import org.example.Exceptions.ValidationException;

public interface ICook {
    String getExpertiseLevel();
    void setExpertiseLevel(String expertise) throws ValidationException;
    void completeOrder(Order order) throws ValidationException;
}
