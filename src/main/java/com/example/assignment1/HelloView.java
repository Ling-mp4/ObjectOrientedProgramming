package com.example.assignment1;

import com.example.assignment1.model.*;
import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.time.LocalDate;

public class HelloView {

    private final HelloController helloController;

    private final TabPane tabPane;

    private Text systemText;
    private Text purchaseSystemText;
    private Text maintenanceSystemText;

    private TextField nameField;
    private TextField emailField;
    private TextField dobField;
    private TextField removeField;
    private TextArea displayArea;

    private ComboBox<Customer> customerComboBox;
    private ComboBox<Product> productComboBox;
    private Spinner<Integer> quantitySpinner;
    private TextArea purchaseDisplayArea;
    private Label totalLabel;

    private TextField productNameField;
    private TextField productStockField;
    private TextField productPriceField;
    private TextField productRemoveField;
    private TextArea productDisplayArea;

    private Button saveButton;
    private Button loadButton;
    private Button exitButton;

    public HelloView(HelloController helloController, Stage primaryStage) {
        this.helloController = helloController;
        helloController.setView(this);

        tabPane = new TabPane();

        Tab customerTab = new Tab("Customers");
        customerTab.setContent(createCustomerTab());

        Tab maintenanceTab = new Tab("Maintenance");
        maintenanceTab.setContent(createMaintenanceTab());

        Tab purchaseTab = new Tab("Purchases");
        purchaseTab.setContent(createPurchaseTab());

        customerTab.setClosable(false);
        maintenanceTab.setClosable(false);
        purchaseTab.setClosable(false);

        tabPane.getTabs().addAll(customerTab, purchaseTab, maintenanceTab);
    }

    private VBox createCustomerTab() {
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(10));

        nameField = new TextField();
        nameField.setPrefWidth(150);
        emailField = new TextField();
        emailField.setPrefWidth(150);
        dobField = new TextField();
        dobField.setPrefWidth(150);
        removeField = new TextField();
        removeField.setPrefWidth(150);
        Button addButton = new Button("Add");
        Button removeButton = new Button("Remove");
        Button listButton = new Button("List");
        displayArea = new TextArea();
        displayArea.setEditable(false);
        systemText = new Text();

        saveButton = new Button("Save");
        loadButton = new Button("Load");
        exitButton = new Button("Exit");


        addButton.setOnAction(_ -> {
            helloController.addCustomer(nameField.getText(), emailField.getText(), dobField.getText());
            refreshCustomerList();
        });
        removeButton.setOnAction(_ -> {
            try {
            int id = Integer.parseInt(removeField.getText());
            helloController.removeCustomer(id);
            refreshCustomerList();
            }
            catch (NumberFormatException ex) {
                showMessage("Invalid ID Format", "Customer");
            }
        });
        listButton.setOnAction(_ -> refreshCustomerList());

        saveButton.setOnAction(_ -> helloController.saveData());

        loadButton.setOnAction(_ -> helloController.loadData());

        exitButton.setOnAction(_ -> confirmExit());

        HBox bottomButtons = new HBox(10, saveButton, loadButton, exitButton);
        bottomButtons.setAlignment(Pos.BOTTOM_RIGHT);

        HBox.setHgrow(systemText, Priority.ALWAYS);

        layout.getChildren().addAll(
                new HBox(10, new Label("Enter Customer Name"), nameField, new Label("Enter Customer ID to Remove"), removeField),
                new HBox(10, new Label("Enter Customer Email:"), emailField),
                new HBox(10, new Label("Enter Customer Date of Birth (dd/MM/yyyy):"), dobField),
                new HBox(5, addButton, removeButton, listButton, systemText),
                displayArea, bottomButtons


        );

        return layout;
    }
    private VBox createPurchaseTab() {
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(10));

        customerComboBox = new ComboBox<>();
        customerComboBox.setPrefWidth(150);
        Button customerInfo = new Button("Customer Info");
        productComboBox = new ComboBox<>();
        productComboBox.setPrefWidth(150);
        Button productInfo = new Button("Product Info");
        quantitySpinner = new Spinner<>(1, 100, 1);
        totalLabel = new Label("€0.00");
        Button purchaseButton = new Button("Confirm Purchase");
        Button resetPurchaseButton = new Button("Reset");
        Button listPurchaseButton = new Button("List");
        purchaseDisplayArea = new TextArea();
        purchaseDisplayArea.setEditable(false);
        Text orderBy = new Text("Order by: ");
        Button sortByDateButton = new Button("Date");
        Button sortByNameButton = new Button("Name");
        saveButton = new Button("Save");
        loadButton = new Button("Load");
        exitButton = new Button("Exit");
        purchaseSystemText = new Text();


        productComboBox.valueProperty().addListener((_, _, _) -> updateTotal());
        quantitySpinner.valueProperty().addListener((_, _, _) -> updateTotal());

        purchaseButton.setOnAction(_ -> {
                Customer customer = customerComboBox.getValue();
                Product product = productComboBox.getValue();
                int quantity = quantitySpinner.getValue();

                if (customer == null || product == null) {
                        purchaseSystemText.setText("Please fill in all fields!");
                        return;
                    }
            try {
                helloController.addPurchase(customer, product, quantity);
                purchaseSystemText.setText("Purchase successful");
            }
            catch (IllegalArgumentException ex) {
                purchaseSystemText.setText("Error " + ex.getMessage());
            }
        });

        customerInfo.setOnAction(_ -> {
            Customer customer = customerComboBox.getValue();

            if (customer != null) {
                int totalSpending = 0;
                for (Purchase purchase: helloController.getPurchases()) {
                    if (purchase.getCustomer().equals(customer)) {
                        totalSpending += purchase.getProduct().getPrice() *  purchase.getQuantity();
                    }
                }
                String message = "Customer Email: " + customer.getEmail() + "\nCustomer date of birth: " + customer.getDob() + "\nTotal Spending: €"+ totalSpending;
                Alert alert = new Alert(Alert.AlertType.INFORMATION, message ,ButtonType.CLOSE);
                alert.setTitle("Customer Information");
                alert.setHeaderText(customer.getName());
                alert.showAndWait();
            }
            else {
                purchaseSystemText.setText("Please select a customer!");
            }
        });
        productInfo.setOnAction(_ -> {
            Product product = productComboBox.getValue();

        if (product != null) {

            LocalDate currentDate = LocalDate.now();
            LocalDate oneMonth = currentDate.minusMonths(1);
            int salesLastMonth = 0;

            for (Purchase purchase : helloController.getPurchases()) {
                if (purchase.getProduct().equals(product)){
                    if (!purchase.getPurchaseDate().isBefore(oneMonth) && !purchase.getPurchaseDate().isAfter(currentDate)) {
                        salesLastMonth += purchase.getQuantity();
                    }
                }
            }

            String message = "Product price: €" + product.getPrice() +  "\nStock remaining: " + product.getStock() + "\nPurchases last month: " + salesLastMonth;
            Alert alert = new Alert(Alert.AlertType.INFORMATION, message ,ButtonType.CLOSE);
            alert.setTitle("Product Information");
            alert.setHeaderText(product.getName());
            alert.showAndWait();
        }
        else {
            purchaseSystemText.setText("Please select a product!");
        }

        });

        resetPurchaseButton.setOnAction(_ -> clearPurchaseFields());
        listPurchaseButton.setOnAction(_ -> refreshPurchaseList(helloController.getPurchases()));

        sortByNameButton.setOnAction(_ -> helloController.sortByName());
        sortByDateButton.setOnAction(_ -> helloController.sortByDate());

        saveButton.setOnAction(_ -> helloController.saveData());
        loadButton.setOnAction(_ -> helloController.loadData());

        exitButton.setOnAction(_ -> confirmExit());

        HBox bottomButtons = new HBox(10, saveButton, loadButton, exitButton);
        bottomButtons.setAlignment(Pos.BOTTOM_RIGHT);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox orderButtons = new HBox(10, orderBy, sortByNameButton, sortByDateButton);
        bottomButtons.setAlignment(Pos.BOTTOM_RIGHT);

        layout.getChildren().addAll(
                new HBox(10, new Label("Select Customer:"), customerComboBox, customerInfo, new Label("Select Product:"), productComboBox, productInfo),
                new HBox(10, new Label("Select Quantity:"), quantitySpinner),
                new HBox(10, new Label("Total:"), totalLabel),
                new HBox(5, purchaseButton, resetPurchaseButton, listPurchaseButton,purchaseSystemText, spacer, orderButtons),
                purchaseDisplayArea, bottomButtons
        );

        return layout;
    }

    private VBox createMaintenanceTab() {
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(10));

        productNameField = new TextField();
        productStockField = new TextField();
        productPriceField = new TextField();
        productRemoveField = new TextField();
        productDisplayArea = new TextArea();
        productDisplayArea.setEditable(false);
        Button addProductButton = new Button("Add");
        Button removeProductButton = new Button("Remove");
        Button listProductButton = new Button("List");
        saveButton = new Button("Save");
        loadButton = new Button("Load");
        exitButton = new Button("Exit");
        maintenanceSystemText = new Text();


        addProductButton.setOnAction(_ -> {
            helloController.addProduct(
                    productNameField.getText(),
                    productStockField.getText(),
                    productPriceField.getText()
            );

            refreshProductList();
        });
        removeProductButton.setOnAction(_ -> {
            try {
                int id = Integer.parseInt(productRemoveField.getText());
                helloController.removeProduct(id);
                refreshProductList();
            }
            catch(NumberFormatException ex) {
                showMessage("Invalid Id Format", "Maintenance");
            }
        });

        listProductButton.setOnAction(_ -> refreshProductList());

        saveButton.setOnAction(_ -> helloController.saveData());

        loadButton.setOnAction(_ -> helloController.loadData());

        exitButton.setOnAction(_ -> confirmExit());

        HBox bottomButtons = new HBox(10, saveButton, loadButton, exitButton);
        bottomButtons.setAlignment(Pos.BOTTOM_RIGHT);

        layout.getChildren().addAll(
                new HBox(10, new Label("Enter Product Name:"), productNameField, new Label("Enter Product ID to Remove:"), productRemoveField),
                new HBox(10, new Label("Enter Product Stock:"), productStockField),
                new HBox(10, new Label("Enter Product Price:"), productPriceField),
                new HBox(5, addProductButton, removeProductButton, listProductButton, maintenanceSystemText),
                productDisplayArea, bottomButtons
        );
        return layout;
    }

    public void refreshComboBoxes (ObservableList<Customer> customers, ObservableList<Product> products) {
        customerComboBox.setItems(customers);
        productComboBox.setItems(products);
    }

    public void refreshCustomerList() {
        StringBuilder sb = new StringBuilder();
        sb.append("ID    | Name                                    | Email                                            | Date of Birth\n");
        sb.append("-----------------------------------------------------------------------------------------------------------------\n");
        helloController.getCustomers().forEach(customer -> sb.append(customer.toLongString()));
        displayArea.setText(sb.toString());
    }
    public void refreshProductList() {
        StringBuilder sb = new StringBuilder();
        sb.append("ID    | Name                                            | Stock      | Price\n");
        sb.append("-----------------------------------------------------------------------------------------------------------------\n");
        helloController.getProducts().forEach(product -> sb.append(product.toLongString()));
        productDisplayArea.setText(sb.toString());
    }
    public void refreshPurchaseList(ObservableList<Purchase> purchases) {
        StringBuilder sb = new StringBuilder();
        sb.append("Customer Name                                    | Product Name                                    | Quantity | Purchase Date\n");
        sb.append("-----------------------------------------------------------------------------------------------------------------\n");
        purchases.forEach(purchase -> sb.append(purchase.toLongString()));
        purchaseDisplayArea.setText(sb.toString());
    }
    private void updateTotal() {
        Product product = productComboBox.getValue();
        if (product != null) {
            double total = product.getPrice() * quantitySpinner.getValue();
            totalLabel.setText(String.format("€%.2f", total));
        }
        else {
            totalLabel.setText("€0.00");
        }
    }

    public void clearCustomerFields() {
        nameField.clear();
        emailField.clear();
        dobField.clear();
    }

    public void clearProductFields() {
        productNameField.clear();
        productStockField.clear();
        productPriceField.clear();
    }
    public void clearPurchaseFields() {
        customerComboBox.getSelectionModel().clearSelection();
        productComboBox.getSelectionModel().clearSelection();
        quantitySpinner.getValueFactory().setValue(1);
        totalLabel.setText("€0.00");
    }

    public void showMessage(String message, String tabName) {
        switch(tabName) {
            case "Customer": systemText.setText(message); break;
            case "Purchase": purchaseSystemText.setText(message); break;
            case "Maintenance": maintenanceSystemText.setText(message); break;
            case "All": systemText.setText(message);
                        purchaseSystemText.setText(message);
                        maintenanceSystemText.setText(message); break;
        }
    }

    private void confirmExit() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Would you like to save before exiting?", ButtonType.YES, ButtonType.NO, ButtonType.CANCEL);
        alert.showAndWait().ifPresent(result -> {
            if (result == ButtonType.YES) {
                helloController.saveData();
                Platform.exit();
            }
            else if (result == ButtonType.NO) {
                Platform.exit();
            }
        });
    }

    public TabPane getTabPane() {
        return tabPane;
    }

}
