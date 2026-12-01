package view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.SavingsAccount; // Just for UI display initialization purposes

public class AccountView extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Banking System - Account View");

        // UI Components (Boundary Layer)
        Label titleLabel = new Label("Account Management Dashboard");
        Label balanceLabel = new Label("Current Balance: BWP 1000.00");
        
        TextField depositInputField = new TextField();
        depositInputField.setPromptText("Enter deposit amount");
        
        Button depositButton = new Button("Make Deposit");
        Label messageLabel = new Label();

        // Event Handling: UI delegates logic (Will connect to Controller in Week 6)
        depositButton.setOnAction(e -> {
            String input = depositInputField.getText();
            try {
                double amount = Double.parseDouble(input);
                if (amount > 0) {
                    messageLabel.setText("Deposit request submitted for: BWP " + amount);
                    // Note: In Week 6, this will call the Controller instead of direct model updates!
                } else {
                    messageLabel.setText("Please enter a positive amount.");
                }
            } catch (NumberFormatException ex) {
                messageLabel.setText("Error: Invalid numeric input.");
            }
        });

        // Layout container
        VBox vbox = new VBox(10);
        vbox.setPadding(new Insets(15));
        vbox.getChildren().addAll(titleLabel, balanceLabel, depositInputField, depositButton, messageLabel);

        Scene scene = new Scene(vbox, 400, 300);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}