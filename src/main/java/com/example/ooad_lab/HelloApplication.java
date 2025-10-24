package com.example.ooad_lab;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    private Stage stage;

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        initUI();
        stage.show();
    }

    private void initUI() {
        Label hello = new Label("Hello, World!");
        StackPane root = new StackPane(hello);
        Scene scene = new Scene(root, 300, 150);
        stage.setTitle("Hello");
        stage.setScene(scene);
    }

    public static void main(String[] args) {
        launch();
    }
}