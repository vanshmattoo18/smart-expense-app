package com.expenseapp.services;

import com.expenseapp.models.Expense;
import java.util.ArrayList;
import java.util.List;

public class ExpenseService {
    private static ExpenseService instance;
    private List<Expense> expenses;
    
    private ExpenseService() {
        this.expenses = new ArrayList<>();
    }
    
    public static synchronized ExpenseService getInstance() {
        if (instance == null) {
            instance = new ExpenseService();
        }
        return instance;
    }
    
    public void addExpense(Expense expense) {
        if (expense != null) {
            expenses.add(expense);
        }
    }
    
    public List<Expense> getAllExpenses() {
        return new ArrayList<>(expenses);
    }
    
    public double getTotalExpenses() {
        return expenses.stream().mapToDouble(Expense::getAmount).sum();
    }
}
