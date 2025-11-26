package com.expenseapp.services;

import com.expenseapp.models.Expense;
import java.io.*;
import java.util.List;

public class FileService {
    private static final String FILE_NAME = "expenses.txt";
    private static FileService instance;
    
    private FileService() {}
    
    public static synchronized FileService getInstance() {
        if (instance == null) {
            instance = new FileService();
        }
        return instance;
    }
    
    public void saveExpenses(List<Expense> expenses) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(FILE_NAME))) {
            oos.writeObject(expenses);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    @SuppressWarnings("unchecked")
    public List<Expense> loadExpenses() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return new java.util.ArrayList<>();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(file))) {
            return (List<Expense>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new java.util.ArrayList<>();
        }
    }
}
