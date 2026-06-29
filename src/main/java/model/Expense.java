package model;

public class Expense {
    private int id;
    private String name;
    private double amount;
    private String category;

    public Expense(int id, String name, double amount, String category) {
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | ₹" + amount + " | " + category;
    }
}