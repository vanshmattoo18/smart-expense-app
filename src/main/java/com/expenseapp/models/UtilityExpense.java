package com.expenseapp.models;
import com.expenseapp.exceptions.InvalidAmountException;
import com.expenseapp.exceptions.InvalidDescriptionException;

public class UtilityExpense extends Expense {
    public UtilityExpense(String description, double amount) 
            throws InvalidDescriptionException, InvalidAmountException {
        super(description, amount, "UTILITIES");
    }
}
