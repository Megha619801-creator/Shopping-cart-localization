package com.example.cart;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.*;

public class ShoppingCartController {

    @FXML private ComboBox<String> languageComboBox;
    @FXML private Button confirmLanguageButton;
    @FXML private Label numberOfItemsLabel;
    @FXML private TextField numberOfItemsField;
    @FXML private Button enterItemsButton;
    @FXML private VBox itemsContainer;
    @FXML private Button calculateTotalButton;
    @FXML private Label totalLabel;

    private ResourceBundle bundle;
    private final ShoppingCartCalculator calculator = new ShoppingCartCalculator();

    private final Map<String, Locale> localeMap = Map.of(
            "English", new Locale("en", "US"),
            "Suomi", new Locale("fi", "FI"),
            "Svenska", new Locale("sv", "SE"),
            "日本語", new Locale("ja", "JP"),
            "العربية", new Locale("ar", "AR")
    );

    @FXML
    public void initialize() {
        languageComboBox.setItems(FXCollections.observableArrayList(localeMap.keySet()));
        languageComboBox.getSelectionModel().select("English");

        setLocale(localeMap.get("English"));

        confirmLanguageButton.setOnAction(e -> {
            String selected = languageComboBox.getValue();
            setLocale(localeMap.get(selected));
        });

        enterItemsButton.setOnAction(e -> createItemInputs());
        calculateTotalButton.setOnAction(e -> calculateTotal());
    }

    private void setLocale(Locale locale) {
        bundle = ResourceBundle.getBundle("MessagesBundle", locale);
        updateTexts();
    }

    private void updateTexts() {
        numberOfItemsLabel.setText(bundle.getString("label.numberOfItems"));
        enterItemsButton.setText(bundle.getString("button.enterItems"));
        calculateTotalButton.setText(bundle.getString("button.calculateTotal"));
        confirmLanguageButton.setText(bundle.getString("button.confirmLanguage"));
        totalLabel.setText(bundle.getString("label.total") + " 0");
    }

    private void createItemInputs() {
        itemsContainer.getChildren().clear();

        int count;
        try {
            count = Integer.parseInt(numberOfItemsField.getText());
        } catch (Exception e) {
            showError();
            return;
        }

        for (int i = 0; i < count; i++) {
            HBox row = new HBox(10);

            Label priceLabel = new Label(bundle.getString("label.price"));
            TextField priceField = new TextField();

            Label qtyLabel = new Label(bundle.getString("label.quantity"));
            TextField qtyField = new TextField();

            row.getChildren().addAll(priceLabel, priceField, qtyLabel, qtyField);
            row.setUserData(new TextField[]{priceField, qtyField});

            itemsContainer.getChildren().add(row);
        }
    }

    private void calculateTotal() {
        List<Item> items = new ArrayList<>();

        for (Node node : itemsContainer.getChildren()) {
            TextField[] fields = (TextField[]) node.getUserData();
            try {
                double price = Double.parseDouble(fields[0].getText());
                int qty = Integer.parseInt(fields[1].getText());
                items.add(new Item(price, qty));
            } catch (Exception e) {
                showError();
                return;
            }
        }

        double total = calculator.calculateCartTotal(items);
        totalLabel.setText(bundle.getString("label.total") + " " + total);
    }

    private void showError() {
        Alert alert = new Alert(Alert.AlertType.ERROR, bundle.getString("error.invalidNumber"));
        alert.showAndWait();
    }
}
