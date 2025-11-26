package com.expenseapp.models;
import com.expenseapp.exceptions.InvalidAmountException;
import com.expenseapp.exceptions.InvalidDescriptionException;

public class OtherExpense extends Expense {
    public OtherExpense(String description, double amount) 
            throws InvalidDescriptionException, InvalidAmountException {
        super(description, amount, "OTHER");
    }
}
