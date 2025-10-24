package com.example.ooad_lab;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;

public class HelloApplication extends Application {

    private Stage stage;
    private TextField nameField;
    private TextField emailField;
    private PasswordField passwordField;
    private ToggleGroup genderGroup;
    private DatePicker dobPicker;
    private CheckBox agreeCheck;
    private Button submitButton;

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        initUI();
        stage.show();
    }

    private void initUI() {
        // Controls
        Label title = new Label("Registration Form");
        title.setStyle("-fx-font-size:16px; -fx-font-weight: bold;");

        nameField = new TextField();
        nameField.setPromptText("Full name");

        emailField = new TextField();
        emailField.setPromptText("example@domain.com");

        passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        genderGroup = new ToggleGroup();
        RadioButton maleRadio = new RadioButton("Male");
        maleRadio.setToggleGroup(genderGroup);
        RadioButton femaleRadio = new RadioButton("Female");
        femaleRadio.setToggleGroup(genderGroup);
        RadioButton otherRadio = new RadioButton("Other");
        otherRadio.setToggleGroup(genderGroup);

        dobPicker = new DatePicker();
        dobPicker.setPromptText("Date of birth");

        agreeCheck = new CheckBox("I agree with terms and condition");

        submitButton = new Button("Submit");
        submitButton.setDefaultButton(true);
        submitButton.disableProperty().bind(agreeCheck.selectedProperty().not());

        // Layout: GridPane for form fields
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setMinWidth(100);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPrefWidth(320);
        grid.getColumnConstraints().addAll(col1, col2);

        grid.add(new Label("Name:"), 0, 0);
        grid.add(nameField, 1, 0);

        grid.add(new Label("Email:"), 0, 1);
        grid.add(emailField, 1, 1);

        grid.add(new Label("Password:"), 0, 2);
        grid.add(passwordField, 1, 2);

        grid.add(new Label("Gender:"), 0, 3);
        HBox genders = new HBox(10, maleRadio, femaleRadio, otherRadio);
        grid.add(genders, 1, 3);

        grid.add(new Label("DOB:"), 0, 4);
        grid.add(dobPicker, 1, 4);

        grid.add(agreeCheck, 1, 5);

        HBox buttons = new HBox(submitButton);
        buttons.setAlignment(Pos.CENTER_RIGHT);

        VBox root = new VBox(12, title, grid, buttons);
        root.setPadding(new Insets(16));

        submitButton.setOnAction(e -> validateAndShow());

        Scene scene = new Scene(root, 480, 340);
        stage.setTitle("Registration");
        stage.setScene(scene);
    }

    private void validateAndShow() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String password = passwordField.getText().trim();

        Toggle selected = genderGroup.getSelectedToggle();
        String gender = selected instanceof RadioButton ? ((RadioButton) selected).getText() : null;

        LocalDate dob = dobPicker.getValue();

        StringBuilder errors = new StringBuilder();
        if (name.isEmpty()) errors.append("Name is required.\n");
        if (email.isEmpty()) errors.append("Email is required.\n");
        if (password.isEmpty()) errors.append("Password is required.\n");
        if (gender == null) errors.append("Please select a gender.\n");
        if (dob == null) errors.append("Please select your date of birth.\n");
        if (!agreeCheck.isSelected()) errors.append("You must agree to the terms.\n");

        if (errors.length() > 0) {
            showAlert(Alert.AlertType.ERROR, "Validation error", errors.toString());
            return;
        }

        String message = String.format("Submitted:%nName: %s%nEmail: %s%nGender: %s%nDOB: %s",
                name, email, gender, dob.toString());
        showAlert(Alert.AlertType.INFORMATION, "Form submitted", message);
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert a = new Alert(type);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(content);
        a.showAndWait();
    }

    public static void main(String[] args) {
        launch();
    }
}