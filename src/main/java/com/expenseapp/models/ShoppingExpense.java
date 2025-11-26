package com.expenseapp.models;
import com.expenseapp.exceptions.InvalidAmountException;
import com.expenseapp.exceptions.InvalidDescriptionException;

public class ShoppingExpense extends Expense {
    public ShoppingExpense(String description, double amount) 
            throws InvalidDescriptionException, InvalidAmountException {
        super(description, amount, "SHOPPING");
    }
}
