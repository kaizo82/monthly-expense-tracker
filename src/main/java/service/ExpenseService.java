package service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.Expense;
import utils.FileHandler;
public class ExpenseService {

 private List<Expense> expenses = FileHandler.loadFromFile();
    private int idCounter = expenses.stream().mapToInt(Expense::getId).max().orElse(0) + 1;

    public void addExpense(String name, double amount, String category) {
        Expense expense = new Expense(idCounter++, name, amount, category);
        expenses.add(expense);
        FileHandler.saveToFile(expenses);
    }

    public List<Expense> getAllExpenses() {
        return expenses;
    }
    public double totalExpense() {
        double total = 0;
        for (Expense e : expenses) {
            total += e.getAmount();
        }
        return total;
    }
    public Map<String, Double> categoryWiseExpenses() {
        Map<String, Double> ex = new HashMap<>();
        for (Expense e : expenses) {
            String sr = e.getCategory();
            double am = e.getAmount();
            ex.put(sr, ex.getOrDefault(sr, 0.0) + am);
        }
        return ex;
    }
    public void showInsight() {
        double ttl = totalExpense();
        if (ttl == 0) {
            System.err.println("no data");
        }
        Map<String, Double> exp = categoryWiseExpenses();
        for (String category : exp.keySet()) {
            Double percentage = (exp.get(category) / ttl) * 100;
            if (percentage > 40) {
                System.err.println("High Expenses on " + category + " :- " + percentage);
            }
        }
    }
    public String showCategoryWiseInsight(String category) {
        double ttl = totalExpense();
        if (ttl == 0) return "0%";

        Map<String, Double> exp = categoryWiseExpenses();

        double amount = exp.getOrDefault(category, 0.0);
        double percentage = (amount / ttl) * 100;

        return String.format("%.1f%%", percentage);
    }
    public void deleteExpense(int id) {
        expenses.removeIf(e -> e.getId() == id);
        FileHandler.saveToFile(expenses);
    }
}