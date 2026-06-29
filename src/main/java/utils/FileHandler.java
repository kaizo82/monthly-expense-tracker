package utils;


import model.Expense;

import java.io.*;
import java.util.*;

public class FileHandler {

    private static final String FILE_NAME = "expenses.csv";  // use "//" for path cuz if u use / in java /n(for next line)  /t(for new tab) if use / in between path it give error

    // write data
    public static void saveToFile(List<Expense> expenses) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Expense e : expenses) {
                String line = e.getId() + "," + e.getName() + "," + e.getAmount() + "," + e.getCategory();
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving file");
        }
    }

    // read data
    public static List<Expense> loadFromFile() {
        List<Expense> list = new ArrayList<>();
        File file = new File(FILE_NAME);
        
        if (!file.exists()) {
            return list;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    double amount = Double.parseDouble(parts[2]);
                    String category = parts[3];
                    list.add(new Expense(id, name, amount, category));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file");
        }

        return list;
    }
}