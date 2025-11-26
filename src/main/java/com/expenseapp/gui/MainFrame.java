package com.expenseapp.gui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("Smart Expense Categorizer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        
        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JButton addButton = new JButton("Add New Expense");
        JButton viewButton = new JButton("View All Expenses");
        JButton summaryButton = new JButton("View Summary");
        JButton exitButton = new JButton("Exit");
        
        addButton.addActionListener(e -> new AddExpenseFrame(this).setVisible(true));
        viewButton.addActionListener(e -> new ViewExpensesFrame(this).setVisible(true));
        summaryButton.addActionListener(e -> new SummaryFrame(this).setVisible(true));
        exitButton.addActionListener(e -> System.exit(0));
        
        panel.add(addButton);
        panel.add(viewButton);
        panel.add(summaryButton);
        panel.add(exitButton);
        
        add(panel);
    }
}
