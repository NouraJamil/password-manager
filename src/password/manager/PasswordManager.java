package password.manager;

import java.util.ArrayList;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class PasswordManager extends Application {

    private ArrayList<Password> passwords = new ArrayList<>();
    private TextField txtWebsite;
    private TextField txtUsername;
    private PasswordField txtPassword;
    private TextArea txtNote;
    private Label lblMessage;
    private Label lblStrength;
    private ListView<String> listPasswords = new ListView<>();

    @Override
    public void start(Stage stage) {
        listPasswords.setPrefHeight(150);

        Label title = new Label("Password Manager");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        title.setTextFill(Color.web("#1E3A5F"));

        Image image = new Image(getClass().getResource("/images/PasswordManager.PNG").toExternalForm());
        ImageView imageView = new ImageView(image);

        imageView.setFitWidth(100);
        imageView.setFitHeight(100);
        imageView.setPreserveRatio(true);
        HBox header = new HBox(10);
        header.getChildren().addAll(title, imageView);

        Label lblInfo = new Label("Enter your password details:");

        Label lblWebsite = new Label("Website");
        txtWebsite = new TextField();
        lblWebsite.setFont(Font.font("Arial", FontWeight.BOLD, 12));

        Label lblUsername = new Label("Username");
        txtUsername = new TextField();
        lblUsername.setFont(Font.font("Arial", FontWeight.BOLD, 12));

        Label lblPassword = new Label("Password");
        txtPassword = new PasswordField();
        lblPassword.setFont(Font.font("Arial", FontWeight.BOLD, 12));

        Label lblNote = new Label("Note:");
        lblNote.setFont(Font.font("Arial", FontWeight.BOLD, 12));

        txtNote = new TextArea();
        txtNote.setPrefRowCount(4);

        Button btnAdd = new Button("ADD");
        btnAdd.setStyle("-fx-background-color: #1E3A5F; -fx-text-fill: white; -fx-font-weight: bold;");

        Button btnClear = new Button("Clear");
        btnClear.setStyle("-fx-font-weight: bold;");

        Button btnDelete = new Button("Delete");
        btnDelete.setStyle("-fx-font-weight: bold;");
        lblMessage = new Label();
        lblMessage.setTextFill(Color.web("#0F766E"));
        btnAdd.setOnAction(e -> addPassword());
        btnClear.setOnAction(e -> clearForm());
        btnDelete.setOnAction(e -> deletePassword());

        GridPane root = new GridPane();
        root.setPadding(new Insets(20));
        root.setHgap(5);
        root.setVgap(8);

        root.setBackground(new Background(
                new BackgroundFill(Color.web("#F4F6F9"), null, null)
        ));

        root.add(header, 0, 0, 4, 1);

        root.add(lblInfo, 0, 1, 4, 1);

        root.add(lblWebsite, 0, 3);
        root.add(txtWebsite, 1, 3);

        root.add(lblUsername, 0, 4);
        root.add(txtUsername, 1, 4);

        root.add(lblPassword, 0, 5);
        root.add(txtPassword, 1, 5);

        lblStrength = new Label();
        root.add(lblStrength, 2, 5);
        txtPassword.textProperty().addListener((obs, oldText, newText) -> {
            String strength = checkStrength(newText);
            lblStrength.setText(strength);

            if (strength.equals("Weak")) {
                lblStrength.setTextFill(Color.web("#DC2626"));
            }
            if (strength.equals("Medium")) {
                lblStrength.setTextFill(Color.web("#D97706"));
            }
            if (strength.equals("Strong")) {
                lblStrength.setTextFill(Color.web("#16A34A"));
            }
        });
        root.add(lblNote, 0, 6);
        root.add(txtNote, 0, 7, 4, 1);

        root.add(btnAdd, 1, 8);
        root.add(btnClear, 2, 8);
        root.add(btnDelete, 3, 8);
        root.add(lblMessage, 0, 9, 4, 1);

        root.add(new Label("Saved Passwords:"), 0, 10);
        root.add(listPasswords, 0, 11, 4, 1);
        Scene scene = new Scene(root, 450, 500);

        stage.setTitle("Password Manager");
        stage.setScene(scene);
        stage.show();
    }

    private void addPassword() {

        if (txtWebsite.getText().isEmpty()
                || txtUsername.getText().isEmpty()
                || txtPassword.getText().isEmpty()) {

            lblMessage.setText("Please fill in all fields.");
            return;
        }

        Password p = new Password(
                txtWebsite.getText(),
                txtUsername.getText(),
                txtPassword.getText(),
                txtNote.getText()
        );

        passwords.add(p);

        listPasswords.getItems().add(
                "Website: " + p.getWebsite()
                + "\nUsername: " + p.getUsername()
                + "\nNote: " + p.getNote()
                + "\n----------------------"
        );
        clearForm();
        lblMessage.setText("✔ Password Saved!");

    }

    private void deletePassword() {
        int index = listPasswords.getSelectionModel().getSelectedIndex();
        if (index == -1) {
            lblMessage.setText("Select a password to delete.");
            return;
        }
        passwords.remove(index);
        listPasswords.getItems().remove(index);
        lblMessage.setText("Password deleted.");
    }

    private void clearForm() {

        txtWebsite.clear();
        txtUsername.clear();
        txtPassword.clear();
        txtNote.clear();

        lblMessage.setText("");
    }

    private String checkStrength(String password) {
        int score = 0;
        if (password.length() >= 8) {
            score++;
        }
        boolean hasUpper = false;
        boolean hasDigit = false;
        boolean hasSymbol = false;

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);

            if (Character.isUpperCase(c)) {
                hasUpper = true;
            }
            if (Character.isDigit(c)) {
                hasDigit = true;
            }
            if (!Character.isLetterOrDigit(c)) {
                hasSymbol = true;
            }
        }
        if (hasUpper) {
            score++;
        }

        if (hasDigit) {
            score++;
        }
        if (hasSymbol) {
            score++;
        }

        if (score <= 1) {
            return "Weak";
        }

        if (score <= 3) {
            return "Medium";
        }

        return "Strong";
    }

    public static void main(String[] args) {
        launch(args);
    }

}
