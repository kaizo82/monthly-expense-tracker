package ui;

import service.ExpenseService;
import model.Expense;
import java.util.*;

public class MainUI {

    private ExpenseService service = new ExpenseService();
    private Scanner sc = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\n1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Delete Expense");
            System.err.println("4. showAnalytics");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addExpense();
                case 2 -> viewExpenses();
                case 3 -> deleteExpense();
                case 4 -> showAnalytics();
                case 5->  {return;}
                default -> System.out.println("Invalid choice");
            }
        }
    }

    private void addExpense() {
        System.out.print("Enter name: ");
        String name = sc.next();

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();

        System.out.print("Enter category: ");
        String category = sc.next();

        service.addExpense(name, amount, category);
    }

    private void viewExpenses() {
        List<Expense> list = service.getAllExpenses();
        for (Expense e : list) {
            System.out.println(e);
        }
    }

    public void showAnalytics() {
        if (service.getAllExpenses().isEmpty()) {
            System.err.println("no expense press 1 to add expense");
        } else {
            System.err.println("total expenses => " + service.getAllExpenses());
            System.err.println(" Category wise Expense =>");
            Map<String, Double> map = service.categoryWiseExpenses();
            for (String catag : map.keySet()) {
                System.err.println(catag + " => " + map.get(catag) + " " + service.showCategoryWiseInsight(catag));
            }
        }
    }
    private void deleteExpense() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        service.deleteExpense(id);
    }
}