package com.expenseapp;

import com.expenseapp.gui.MainFrame;
import com.expenseapp.services.ExpenseService;
import com.expenseapp.services.FileService;
import javax.swing.SwingUtilities;

public class AppLauncher {
    public static void main(String[] args) {
        FileService fileService = FileService.getInstance();
        ExpenseService expenseService = ExpenseService.getInstance();
        expenseService.getAllExpenses().addAll(fileService.loadExpenses());
        
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
        
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            fileService.saveExpenses(expenseService.getAllExpenses());
        }));
    }
}
