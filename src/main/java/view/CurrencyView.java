package view;

import controller.CurrencyController;
import entity.Currency;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class CurrencyView extends Application {

    private CurrencyController controller = new CurrencyController();

    private ComboBox<Currency> fromBox = new ComboBox<>();
    private ComboBox<Currency> toBox = new ComboBox<>();

    private Label errorLabel = new Label();

    @Override
    public void start(Stage stage) {

        Label title = new Label("Currency Converter");
        title.getStyleClass().add("title");

        Label instructions = new Label(
                "Enter an amount, select currencies and click Convert.");
        instructions.setWrapText(true);

        TextField amountField = new TextField();
        amountField.setPromptText("Enter amount");

        errorLabel.getStyleClass().add("error");
        errorLabel.setWrapText(true);

        loadCurrencies();

        fromBox.setMaxWidth(Double.MAX_VALUE);
        toBox.setMaxWidth(Double.MAX_VALUE);

        VBox fromLayout = new VBox(5,
                new Label("From currency"), fromBox);

        VBox toLayout = new VBox(5,
                new Label("To currency"), toBox);

        HBox currencyLayout = new HBox(10,
                fromLayout, toLayout);

        HBox.setHgrow(fromLayout, Priority.ALWAYS);
        HBox.setHgrow(toLayout, Priority.ALWAYS);

        Button convertButton = new Button("Convert");
        convertButton.setMaxWidth(Double.MAX_VALUE);

        TextField resultField = new TextField();
        resultField.setEditable(false);

        convertButton.setOnAction(event -> {
            try {
                double result = controller.convert(
                        amountField.getText(),
                        fromBox.getValue(),
                        toBox.getValue());

                resultField.setText(String.format("%.2f", result));
                errorLabel.setText("");

            } catch (NumberFormatException e) {
                resultField.clear();
                errorLabel.setText("Please enter a valid amount.");

            } catch (IllegalArgumentException e) {
                resultField.clear();
                errorLabel.setText(e.getMessage());

            } catch (RuntimeException e) {
                resultField.clear();
                errorLabel.setText("Database operation failed.");
            }
        });

        Button addButton = new Button("Add Currency");
        addButton.setMaxWidth(Double.MAX_VALUE);

        addButton.setOnAction(event -> {
            AddCurrencyView.show(stage, controller);
            loadCurrencies();
            resultField.clear();
        });

        VBox root = new VBox(12,
                title,
                instructions,
                new Label("Amount"),
                amountField,
                currencyLayout,
                convertButton,
                new Label("Converted amount"),
                resultField,
                addButton,
                errorLabel);

        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 500, 450);

        scene.getStylesheets().add(
                getClass().getResource("/style.css").toExternalForm());

        stage.setTitle("Currency Converter - ORM");
        stage.setScene(scene);
        stage.show();
    }

    private void loadCurrencies() {
        try {
            fromBox.getItems().setAll(controller.getCurrencies());
            toBox.getItems().setAll(fromBox.getItems());

            fromBox.getSelectionModel().selectFirst();
            toBox.getSelectionModel().select(1);

            errorLabel.setText("");

        } catch (RuntimeException e) {
            errorLabel.setText("Database connection failed.");
        }
    }
}