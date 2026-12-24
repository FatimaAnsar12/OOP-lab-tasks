import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class RestaurantAppSystem extends Application {

    private static final String FILE_NAME = "orders.txt";
    private static final String[] FOODS = {"Burger", "Pizza", "Pasta", "Fries"};
    private static final int[] PRICES = {350, 900, 500, 200};
    private static final int CHEESE_PRICE = 100;

    private Stage stage;
    private Scene form1;

    // Messages dikhane wale labels
    private final Label form1Message = new Label();
    private final Label form2Message = new Label();

    // Form 1 ke controls
    private final TextField nameField = new TextField();
    private final TextField phoneField = new TextField();
    private final ToggleGroup tableGroup = new ToggleGroup();
    private final ToggleGroup typeGroup = new ToggleGroup();
    private final ToggleGroup spiceGroup = new ToggleGroup();
    private final CheckBox[] foodBoxes = new CheckBox[FOODS.length];
    private final CheckBox cheeseBox = new CheckBox("Extra Cheese (Rs. " + CHEESE_PRICE + ")");

    @Override
    public void start(Stage primaryStage) {
        stage = primaryStage;
        form1 = createForm1();
        stage.setTitle("Restaurant Order System");
        stage.setScene(form1);
        stage.show();
    }

    // ---------- FORM 1: Customer & Order Details ----------
    private Scene createForm1() {
        VBox foodBox = new VBox(5);
        for (int i = 0; i < FOODS.length; i++) {
            foodBoxes[i] = new CheckBox(FOODS[i] + " (Rs. " + PRICES[i] + ")");
            foodBox.getChildren().add(foodBoxes[i]);
        }

        Button next = new Button("Next");
        Button clear = new Button("Clear");
        next.setOnAction(e -> goToSummary());
        clear.setOnAction(e -> clearForm());

        VBox root = new VBox(8,
                new Label("Customer Name:"), nameField,
                new Label("Phone Number:"), phoneField,
                new Label("Table Number:"), radioRow(tableGroup, "1", "2", "3", "4", "5"),
                new Label("Food Items:"), foodBox,
                new Label("Order Type:"), radioRow(typeGroup, "Dine-in", "Takeaway"),
                cheeseBox,
                new Label("Spice Level:"), radioRow(spiceGroup, "Mild", "Medium", "Hot"),
                new HBox(10, next, clear),
                form1Message);

        return makeScene(root);
    }

    // ---------- FORM 2: Order Summary + File Handling ----------
    private void goToSummary() {
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String foods = "";
        int total = 0;

        for (int i = 0; i < FOODS.length; i++) {
            if (foodBoxes[i].isSelected()) {
                foods += (foods.isEmpty() ? "" : ", ") + FOODS[i];
                total += PRICES[i];
            }
        }

        if (name.isEmpty() || phone.isEmpty() || foods.isEmpty()
                || tableGroup.getSelectedToggle() == null
                || typeGroup.getSelectedToggle() == null
                || spiceGroup.getSelectedToggle() == null) {
            form1Message.setText("Please fill in all the details.");
            return;
        }

        if (cheeseBox.isSelected()) {
            total += CHEESE_PRICE;
        }

        form1Message.setText("");
        form2Message.setText("");

        String summary = "Customer Name: " + name
                + "\nSelected Food: " + foods
                + "\nTable Number: " + selected(tableGroup)
                + "\nOrder Type: " + selected(typeGroup)
                + "\nExtra Cheese: " + (cheeseBox.isSelected() ? "Yes" : "No")
                + "\nSpice Level: " + selected(spiceGroup)
                + "\nTotal Bill: Rs. " + total;

        String record = "Phone: " + phone + "\n" + summary;

        TextArea area = new TextArea();
        area.setEditable(false);
        area.setPrefHeight(250);

        Button save = new Button("Save");
        Button append = new Button("Append");
        Button read = new Button("Read File");
        Button back = new Button("Back");

        // Save: purana data mita kar sirf ye order likhta hai
        save.setOnAction(e -> {
            if (writeOrder(record, false)) {
                form2Message.setText("Order saved successfully. Old data was replaced.");
            }
        });
        // Append: purane orders ke neeche naya order add karta hai
        append.setOnAction(e -> {
            if (writeOrder(record, true)) {
                form2Message.setText("Order appended to file successfully.");
            }
        });
        read.setOnAction(e -> {
            form2Message.setText("");
            area.setText(readOrders());
        });
        back.setOnAction(e -> stage.setScene(form1));

        VBox root = new VBox(15, new Label(summary),
                new HBox(10, save, append, read, back),
                form2Message, area);
        stage.setScene(makeScene(root));
    }

    // File mein likhna (append = true ho to add, false ho to overwrite)
    private boolean writeOrder(String record, boolean append) {
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_NAME, append))) {
            out.println(record);
            out.println("-----------------------------");
            if (out.checkError()) {
                form2Message.setText("Could not save the file.");
                return false;
            }
            return true;
        } catch (IOException ex) {
            form2Message.setText("File error: " + ex.getMessage());
            return false;
        }
    }

    // File se parhna
    private String readOrders() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return "No orders have been saved yet.";
        }
        StringBuilder text = new StringBuilder();
        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = in.readLine()) != null) {
                text.append(line).append("\n");
            }
        } catch (IOException ex) {
            return "Could not read the file: " + ex.getMessage();
        }
        return text.toString();
    }

    // ---------- Helper methods ----------
    private HBox radioRow(ToggleGroup group, String... options) {
        HBox row = new HBox(10);
        for (String option : options) {
            RadioButton button = new RadioButton(option);
            button.setToggleGroup(group);
            row.getChildren().add(button);
        }
        return row;
    }

    private String selected(ToggleGroup group) {
        return ((RadioButton) group.getSelectedToggle()).getText();
    }

    private void clearForm() {
        nameField.clear();
        phoneField.clear();
        tableGroup.selectToggle(null);
        typeGroup.selectToggle(null);
        spiceGroup.selectToggle(null);
        for (CheckBox box : foodBoxes) {
            box.setSelected(false);
        }
        cheeseBox.setSelected(false);
        form1Message.setText("");
    }

    private Scene makeScene(VBox root) {
        root.setPadding(new Insets(20));
        return new Scene(root, 420, 640);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
