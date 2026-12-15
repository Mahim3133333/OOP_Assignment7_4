package view;

import controller.CurrencyController;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class AddCurrencyView {

    public static void show(Stage owner, CurrencyController controller) {

        Stage stage = new Stage();
        stage.initOwner(owner);
        stage.initModality(Modality.APPLICATION_MODAL);

        Label title = new Label("Add Currency");
        title.getStyleClass().add("title");

        TextField abbreviationField = new TextField();
        TextField nameField = new TextField();
        TextField rateField = new TextField();

        Button addButton = new Button("Add Currency");
        addButton.setMaxWidth(Double.MAX_VALUE);

        Label errorLabel = new Label();
        errorLabel.getStyleClass().add("error");
        errorLabel.setWrapText(true);

        addButton.setOnAction(event -> {
            try {
                controller.addCurrency(
                        abbreviationField.getText(),
                        nameField.getText(),
                        rateField.getText());

                stage.close();

            } catch (NumberFormatException e) {
                errorLabel.setText("Please enter a valid exchange rate.");

            } catch (IllegalArgumentException e) {
                errorLabel.setText(e.getMessage());

            } catch (RuntimeException e) {
                errorLabel.setText("Could not save currency.");
            }
        });

        VBox root = new VBox(10,
                title,
                new Label("Abbreviation"),
                abbreviationField,
                new Label("Currency name"),
                nameField,
                new Label("Exchange rate"),
                rateField,
                addButton,
                errorLabel);

        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 350, 380);

        scene.getStylesheets().add(
                AddCurrencyView.class.getResource("/style.css")
                        .toExternalForm());

        stage.setTitle("Add Currency");
        stage.setScene(scene);
        stage.showAndWait();
    }
}