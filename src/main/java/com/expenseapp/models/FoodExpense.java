package com.expenseapp.models;
import com.expenseapp.exceptions.InvalidAmountException;
import com.expenseapp.exceptions.InvalidDescriptionException;

public class FoodExpense extends Expense {
    public FoodExpense(String description, double amount) 
            throws InvalidDescriptionException, InvalidAmountException {
        super(description, amount, "FOOD");
    }
}
