package com.awtlaw.student_wellness_app.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.sql.SQLException;

public class SignUpController {

    @FXML
    private TextField tf_username;
    @FXML
    private TextField tf_stu_id;
    @FXML
    private TextField tf_email;
    @FXML
    private PasswordField tf_password;
    @FXML
    private PasswordField tf_confirm_password;

    @FXML
    private void handleCreateAccount() {
        System.out.println("STARTING SIGNUP...");

        String username = tf_username.getText();
        String studentId = tf_stu_id.getText().trim().toUpperCase();
        String email = tf_email.getText();
        String password = tf_password.getText();
        String confirmPassword = tf_confirm_password.getText();
        System.out.println("Username: " + username);
        System.out.println("Student ID: " + studentId);

        // validation
        if (username.isEmpty() || studentId.isEmpty() || email.isEmpty()
                || password.isEmpty() || confirmPassword.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "All fields are required");
            return;
        }
        // validate email
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            showAlert(Alert.AlertType.ERROR, "Invalid email format");
            return;
        }
        //Check if both passwords match
        if (!password.equals(confirmPassword)) {
            showAlert(Alert.AlertType.ERROR, "Passwords do not match");
            return;
        }

        // validate student ID format
        if (!studentId.matches("01\\d{2}\\d{4}[BD]")) {
            showAlert(Alert.AlertType.ERROR,
                    "Invalid Student ID format.\nUse: 01YYNNNNP (e.g. 01231234B)");
            return;
        }


        try (Connection conn = com.awtlaw.student_wellness_app.model.DBUtils.getConnection()) {

            // check duplicate student ID
            String checkSql = "SELECT 1 FROM users WHERE stu_id = ?";
           try(PreparedStatement checkStmt = conn.prepareStatement(checkSql)){
               checkStmt.setString(1, studentId);

               try(ResultSet rs = checkStmt.executeQuery()){
                   if (rs.next()) {
                       System.out.println("DUPLICATE ID FOUND");
                       showAlert(Alert.AlertType.ERROR, "Student ID already exists");
                       return;
                   }
               }


           }


            // hash password
            String hashedPassword =
                    com.awtlaw.student_wellness_app.model.PasswordUtils.hashPassword(password);
            System.out.println("Connected DB: " + conn.getCatalog());
            System.out.println("Password length: " + hashedPassword.length());

            // insert user into database
            String insertSql =
                    "INSERT INTO users (stu_id, user_name, email, password) VALUES (?, ?, ?, ?)";

            try(PreparedStatement stmt = conn.prepareStatement(insertSql)){
                stmt.setString(1, studentId);
                stmt.setString(2, username);
                stmt.setString(3, email);
                stmt.setString(4, hashedPassword);

                stmt.executeUpdate();
            }


            showAlert(Alert.AlertType.INFORMATION, "Account created successfully!");

            ClearFields();

        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error creating account");
        }
    }

    private void ClearFields() {
        tf_username.clear();
        tf_stu_id.clear();
        tf_email.clear();
        tf_password.clear();
        tf_confirm_password.clear();
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setTitle("Sign Up");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void goToLogIn(javafx.event.ActionEvent event) {
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(
                    getClass().getResource("/com/awtlaw/student_wellness_app/view/LogIn.fxml")
            );

            javafx.scene.Parent root = loader.load();

            javafx.stage.Stage stage = (javafx.stage.Stage)
                    ((javafx.scene.Node) event.getSource())
                            .getScene().getWindow();

            stage.setScene(new javafx.scene.Scene(root));
            stage.setTitle("Log In");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}