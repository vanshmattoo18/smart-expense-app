package com.expenseapp.services;

public class CategoryDetector {
    public static String detectCategory(String description) {
        if (description == null || description.trim().isEmpty()) {
            return "UNCATEGORIZED";
        }
        
        String lowerDesc = description.toLowerCase();
        
        if (containsAny(lowerDesc, "food", "pizza", "burger", "coffee", "restaurant", "lunch", "dinner")) {
            return "FOOD";
        } else if (containsAny(lowerDesc, "uber", "taxi", "petrol", "bus", "train", "flight", "travel")) {
            return "TRAVEL";
        } else if (containsAny(lowerDesc, "clothes", "amazon", "shoes", "shopping", "store", "mall")) {
            return "SHOPPING";
        } else if (containsAny(lowerDesc, "electricity", "wifi", "water", "bill", "internet", "phone")) {
            return "UTILITIES";
        }
        
        return "OTHER";
    }
    
    private static boolean containsAny(String str, String... terms) {
        for (String term : terms) {
            if (str.contains(term)) {
                return true;
            }
        }
        return false;
    }
}
