package com.expenseapp.gui;

import com.expenseapp.models.*;
import com.expenseapp.services.CategoryDetector;
import com.expenseapp.services.ExpenseService;
import com.expenseapp.exceptions.InvalidAmountException;
import com.expenseapp.exceptions.InvalidDescriptionException;
import javax.swing.*;
import java.awt.*;

public class AddExpenseFrame extends JFrame {
    private JTextField descriptionField;
    private JTextField amountField;
    private JLabel categoryLabel;
    private ExpenseService expenseService;
    
    public AddExpenseFrame(JFrame parent) {
        super("Add New Expense");
        this.expenseService = ExpenseService.getInstance();
        
        setLayout(new GridLayout(4, 2, 10, 10));
        setSize(400, 200);
        setLocationRelativeTo(parent);
        
        add(new JLabel("Description:"));
        descriptionField = new JTextField();
        add(descriptionField);
        
        add(new JLabel("Amount:"));
        amountField = new JTextField();
        add(amountField);
        
        add(new JLabel("Category:"));
        categoryLabel = new JLabel("Not detected");
        add(categoryLabel);
        
        JButton saveButton = new JButton("Save Expense");
        saveButton.addActionListener(e -> saveExpense());
        add(saveButton);
    }
    
    private void saveExpense() {
        try {
            String description = descriptionField.getText();
            double amount = Double.parseDouble(amountField.getText());
            String category = CategoryDetector.detectCategory(description);
            
            Expense expense = createExpense(description, amount, category);
            expenseService.addExpense(expense);
            
            JOptionPane.showMessageDialog(this, "Expense added successfully!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid amount", 
                "Error", JOptionPane.ERROR_MESSAGE);
        } catch (InvalidAmountException | InvalidDescriptionException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), 
                "Validation Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "An error occurred: " + ex.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private Expense createExpense(String description, double amount, String category) 
            throws InvalidDescriptionException, InvalidAmountException {
        return switch (category) {
            case "FOOD" -> new FoodExpense(description, amount);
            case "TRAVEL" -> new TravelExpense(description, amount);
            case "SHOPPING" -> new ShoppingExpense(description, amount);
            case "UTILITIES" -> new UtilityExpense(description, amount);
            default -> new OtherExpense(description, amount);
        };
    }
    
    private void clearFields() {
        descriptionField.setText("");
        amountField.setText("");
        categoryLabel.setText("Not detected");
    }
}
