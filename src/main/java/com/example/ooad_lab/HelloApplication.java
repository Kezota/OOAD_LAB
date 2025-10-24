package com.example.ooad_lab;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class HelloApplication extends Application {
    Stage stage;
    Scene scene;
    Scene loginScene = new Scene(new Label("Login Page"), 300, 200);
    BorderPane root;

    // menu
    MenuBar menuBar;
    Button homeMenu;
    Button logoutMenu;
    Menu productsMenu;
    Menu orderMenu;
    MenuItem viewProductsMI;
    MenuItem pastOrdersMI;
    MenuItem currOrdersMI;
    HBox topBar;

    // Labels
    Label homeLbl;

    // Products Page
    BorderPane productsPageBp;
    GridPane form;
    TextField nameTf;
    Spinner<Integer> priceSpinner, stockSpinner;
    Button addProductBtn, deleteProductBtn;
    ScrollPane productsPageSp;
    TableView<Product> productsTable;
    TableColumn<Product, String> productNameCol, productPriceCol, productStockCol;

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        initUI();
        initMenu();
        initTable();

        stage.setTitle("Hello");
        stage.setScene(scene);
        stage.show();
    }

    private void initUI() {
        root = new BorderPane();
        scene = new Scene(root, 400, 400);

        // home page
        homeLbl = new Label("Welcome to Home Page");

        // products page
        productsPageBp = new BorderPane();
        nameTf = new TextField();
        priceSpinner = new Spinner<>(0, 9999, 1);
        stockSpinner = new Spinner<>(0, 1000, 1);
        addProductBtn = new Button("Add Product");
        deleteProductBtn = new Button("Delete Product");

        form = new GridPane();
//        form.addRow(0, new Label("Product Name:"), nameTf);
//        form.addRow(1, new Label("Price:"), priceSpinner);
//        form.addRow(2, new Label("Stock:"), stockSpinner);
//        form.addRow(3, addProductBtn, deleteProductBtn);

        form.add(nameTf, 0, 0);
        form.add(priceSpinner, 0, 1);
        form.add(stockSpinner, 0, 2);
        form.add(addProductBtn, 0, 3);
        form.add(deleteProductBtn, 0, 4);

        productsPageSp = new ScrollPane();
        productsPageBp.setTop(form);
        productsPageSp.setContent(productsPageBp);
        productsPageSp.setFitToWidth(true);

        addProductBtn.setOnAction(event -> {
            String name = nameTf.getText();
            int price = priceSpinner.getValue();
            int stock = stockSpinner.getValue();

            Product newProduct = new Product(name, price, stock);
            productsTable.getItems().add(newProduct);

            nameTf.clear();
            priceSpinner.getValueFactory().setValue(1);
            stockSpinner.getValueFactory().setValue(1);
        });

        deleteProductBtn.setOnAction(event -> {
            Product selectedProduct = productsTable.getSelectionModel().getSelectedItem();
            if (selectedProduct != null) {
                productsTable.getItems().remove(selectedProduct);
            }
        });

        priceSpinner.valueProperty().addListener((observable, oldValue, newValue) -> {
            System.out.println("Price changed to: " + newValue);
        });
    }

    private void initMenu() {
        topBar = new HBox();
        menuBar = new MenuBar();

        homeMenu = new Button("Home");
        logoutMenu = new Button("Logout");

        productsMenu = new Menu("Products");
        orderMenu = new Menu("Orders");

        viewProductsMI = new MenuItem("View Products");
        pastOrdersMI = new MenuItem("Past Orders");
        currOrdersMI = new MenuItem("Current Orders");

        productsMenu.getItems().addAll(viewProductsMI);
        orderMenu.getItems().addAll(pastOrdersMI, currOrdersMI);

        menuBar.getMenus().addAll(productsMenu, orderMenu);
        topBar.getChildren().addAll(menuBar, homeMenu, logoutMenu);

        root.setTop(topBar);

        homeMenu.setOnAction(event -> {
            root.setCenter(homeLbl);
        });

        viewProductsMI.setOnAction(event -> {
            root.setCenter(productsPageSp);
        });

        logoutMenu.setOnAction(e -> {
            stage.setScene(loginScene);
        });
    }

    private void initTable() {
        productsTable = new TableView<>();

        productNameCol = new TableColumn<>("Product Name");
        productPriceCol = new TableColumn<>("Price");
        productStockCol = new TableColumn<>("Stock");

        productNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        productPriceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        productStockCol.setCellValueFactory(new PropertyValueFactory<>("stock"));

        productsTable.getColumns().addAll(productNameCol, productPriceCol, productStockCol);
        productsPageBp.setCenter(productsTable);
    }

    public static void main(String[] args) {
        launch();
    }
}