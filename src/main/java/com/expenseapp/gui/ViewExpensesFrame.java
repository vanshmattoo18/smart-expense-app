package com.expenseapp.gui;

import com.expenseapp.models.Expense;
import com.expenseapp.services.ExpenseService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ViewExpensesFrame extends JFrame {
    public ViewExpensesFrame(JFrame parent) {
        super("All Expenses");
        setSize(600, 400);
        setLocationRelativeTo(parent);
        
        ExpenseService expenseService = ExpenseService.getInstance();
        List<Expense> expenses = expenseService.getAllExpenses();
        
        String[] columnNames = {"Date", "Description", "Amount", "Category"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        
        for (Expense expense : expenses) {
            Object[] row = {
                expense.getDateTime().toLocalDate().toString(),
                expense.getDescription(),
                String.format("$%.2f", expense.getAmount()),
                expense.getCategory()
            };
            model.addRow(row);
        }
        
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
    }
}
