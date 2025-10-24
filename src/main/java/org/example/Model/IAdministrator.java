package org.example.Model;

import org.example.Exceptions.ValidationException;

public interface IAdministrator {
   String getPhone();
   void setPhone(String phone) throws ValidationException;

    void archiveOrder(Order order) throws ValidationException;
}
