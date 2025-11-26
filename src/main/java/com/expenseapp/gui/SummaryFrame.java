package com.expenseapp.gui;

import com.expenseapp.models.Expense;
import com.expenseapp.services.ExpenseService;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SummaryFrame extends JFrame {
    public SummaryFrame(JFrame parent) {
        super("Expense Summary");
        setSize(400, 300);
        setLocationRelativeTo(parent);
        
        ExpenseService expenseService = ExpenseService.getInstance();
        List<Expense> expenses = expenseService.getAllExpenses();
        
        JPanel panel = new JPanel(new GridLayout(0, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        double total = expenses.stream().mapToDouble(Expense::getAmount).sum();
        panel.add(new JLabel(String.format("Total Expenses: $%.2f", total)));
        
        Map<String, Double> categoryTotals = expenses.stream()
            .collect(Collectors.groupingBy(
                Expense::getCategory,
                Collectors.summingDouble(Expense::getAmount)
            ));
        
        panel.add(new JLabel("Category-wise Summary:"));
        for (Map.Entry<String, Double> entry : categoryTotals.entrySet()) {
            panel.add(new JLabel(String.format("  %s: $%.2f", 
                entry.getKey(), entry.getValue())));
        }
        
        if (!expenses.isEmpty()) {
            Expense highest = expenses.stream()
                .max((e1, e2) -> Double.compare(e1.getAmount(), e2.getAmount()))
                .orElse(null);
            Expense lowest = expenses.stream()
                .min((e1, e2) -> Double.compare(e1.getAmount(), e2.getAmount()))
                .orElse(null);
            
            if (highest != null) {
                panel.add(new JLabel(String.format("Highest Expense: $%.2f (%s)", 
                    highest.getAmount(), highest.getDescription())));
            }
            if (lowest != null) {
                panel.add(new JLabel(String.format("Lowest Expense: $%.2f (%s)", 
                    lowest.getAmount(), lowest.getDescription())));
            }
        }
        
        add(new JScrollPane(panel));
    }
}
