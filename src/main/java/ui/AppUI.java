package ui;

import java.util.Map;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Expense;
import service.ExpenseService;

public class AppUI extends Application {

    private ExpenseService service = new ExpenseService();
    private static final double HIGH_EXPENSE_THRESHOLD = 40.0;
    
    private TableView<Expense> table;
    private ObservableList<Expense> data;
    private PieChart chart;
    private TextArea viewArea;

    @Override
    public void start(Stage stage) {

        // 🔹 Table
        table = new TableView<>();
        data = FXCollections.observableArrayList();
        data.addAll(service.getAllExpenses());
        
        TableColumn<Expense, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Expense, Double> amountCol = new TableColumn<>("Amount");
        amountCol.setCellValueFactory(new PropertyValueFactory<>("amount"));

        TableColumn<Expense, String> categoryCol = new TableColumn<>("Category");
        categoryCol.setCellValueFactory(new PropertyValueFactory<>("category"));

        // 🔥 Insight Column
        TableColumn<Expense, String> percentCol = new TableColumn<>("Insight %");
        percentCol.setCellValueFactory(cellData -> {
            String category = cellData.getValue().getCategory();
            return new javafx.beans.property.SimpleStringProperty(
                service.showCategoryWiseInsight(category)
            );
        });

        // 🔥 Color styling
        percentCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item);

                    double val = Double.parseDouble(item.replace("%", ""));
                    if (val > HIGH_EXPENSE_THRESHOLD) {
                        setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
                    } else {
                        setStyle("-fx-text-fill: green;");
                    }
                }
            }
        });

        table.getColumns().addAll(nameCol, amountCol, categoryCol, percentCol);
        table.setItems(data);
        table.setPrefSize(400, 250);

        // 🔹 Chart
        chart = new PieChart();
        chart.setTitle("Expense Distribution");
        chart.setPrefSize(300, 300);

        // 🔹 Summary
        viewArea = new TextArea();
        viewArea.setEditable(false);
        viewArea.setPrefSize(250, 250);
        
        refreshDashboard();

        // 🔹 Inputs
        Label title = new Label("Expense Tracker");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        TextField nameField = new TextField();
        nameField.setPromptText("Enter item");

        TextField amountField = new TextField();
        amountField.setPromptText("Enter amount");

        ComboBox<String> categoryField = new ComboBox<>();
        categoryField.setPromptText("Select category");
        categoryField.getItems().addAll(
            "Food", "Travel", "Shopping", "Bills", "Entertainment", "Health", "Education", "Other"
        );

        Button addButton = new Button("Add Expense");
        Button deleteButton = new Button("Delete Selected Expense");

        // 🔥 Button Logic
        addButton.setOnAction(e -> {
            try {
                String name = nameField.getText().trim();
                if (name.isEmpty()) {
                    throw new IllegalArgumentException("Name cannot be empty");
                }
                
                double amount = Double.parseDouble(amountField.getText());
                if (amount <= 0) {
                    throw new IllegalArgumentException("Amount must be positive");
                }
                
                String category = categoryField.getValue();
                if (category == null) {
                    throw new IllegalArgumentException("Select category");
                }

                service.addExpense(name, amount, category);
                
                // Clear and re-fetch to ensure we have the exact data including correct IDs
                data.clear();
                data.addAll(service.getAllExpenses());

                refreshDashboard();

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setContentText("✅ Expense added!");
                alert.showAndWait();

                nameField.clear();
                amountField.clear();
                categoryField.setValue(null);

            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "❌ Invalid amount format");
            } catch (Exception ex) {
                showAlert(Alert.AlertType.ERROR, "❌ " + ex.getMessage());
            }
        });
        
        deleteButton.setOnAction(e -> {
            Expense selected = table.getSelectionModel().getSelectedItem();
            if (selected == null) {
                showAlert(Alert.AlertType.WARNING, "⚠️ Please select an expense to delete");
                return;
            }
            
            service.deleteExpense(selected.getId());
            data.remove(selected);
            refreshDashboard();
            
            showAlert(Alert.AlertType.INFORMATION, "🗑️ Expense deleted!");
        });

        // 🔹 Input Box
        VBox inputBox = new VBox(10, title, nameField, amountField, categoryField, addButton, deleteButton);
        inputBox.setAlignment(Pos.TOP_LEFT);

        // 🔹 Layout
        GridPane root = new GridPane();
        root.setPadding(new Insets(20));
        root.setHgap(20);
        root.setVgap(20);

        root.setStyle("-fx-background-color: #f4f6f9;");

        root.add(inputBox, 0, 0);
        root.add(chart, 1, 0);
        root.add(table, 0, 1);
        root.add(viewArea, 1, 1);

        // 🔹 Scene
        Scene scene = new Scene(root, 800, 600);
        stage.setScene(scene);
        stage.setTitle("Expense Tracker Dashboard");
        stage.show();
    }
    
    private void refreshDashboard() {
        table.refresh();

        // update chart
        Map<String, Double> map = service.categoryWiseExpenses();
        ObservableList<PieChart.Data> chartData = FXCollections.observableArrayList();

        for (Map.Entry<String, Double> entry : map.entrySet()) {
            chartData.add(new PieChart.Data(entry.getKey(), entry.getValue()));
        }

        chart.setData(chartData);

        // update summary
        viewArea.setText("Total Expenses: ₹" + String.format("%.2f", service.totalExpense()));
    }
    
    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setContentText(message);
        alert.showAndWait();
    }
}