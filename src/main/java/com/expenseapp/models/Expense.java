package com.expenseapp.models;

import java.time.LocalDateTime;
import com.expenseapp.interfaces.Categorizable;
import com.expenseapp.exceptions.InvalidAmountException;
import com.expenseapp.exceptions.InvalidDescriptionException;

public abstract class Expense implements Categorizable {
    private String id;
    private String description;
    private double amount;
    private LocalDateTime dateTime;
    private String category;

    public Expense(String description, double amount, String category) 
            throws InvalidDescriptionException, InvalidAmountException {
        this.id = java.util.UUID.randomUUID().toString();
        setDescription(description);
        setAmount(amount);
        this.category = category;
        this.dateTime = LocalDateTime.now();
    }

    public String getId() { return id; }
    public String getDescription() { return description; }

    public void setDescription(String description) throws InvalidDescriptionException {
        if (description == null || description.trim().isEmpty()) {
            throw new InvalidDescriptionException("Description cannot be empty");
        }
        this.description = description.trim();
    }

    public double getAmount() { return amount; }

    public void setAmount(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than zero");
        }
        this.amount = amount;
    }

    public LocalDateTime getDateTime() { return dateTime; }
    public String getCategory() { return category; }

    @Override
    public String toString() {
        return String.format("%s - $%.2f (%s) - %s", 
            description, amount, category, dateTime.toString());
    }

    @Override
    public String getCategoryName() { return this.category; }
}
