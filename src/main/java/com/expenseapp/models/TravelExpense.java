package com.expenseapp.models;
import com.expenseapp.exceptions.InvalidAmountException;
import com.expenseapp.exceptions.InvalidDescriptionException;

public class TravelExpense extends Expense {
    public TravelExpense(String description, double amount) 
            throws InvalidDescriptionException, InvalidAmountException {
        super(description, amount, "TRAVEL");
    }
}
