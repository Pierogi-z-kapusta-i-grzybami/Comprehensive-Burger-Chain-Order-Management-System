package org.example.Model;

import org.example.Exceptions.ValidationException;

public interface IClient {


    void takeOrder(Order order) throws ValidationException;
}
