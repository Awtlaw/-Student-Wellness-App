package com.awtlaw.student_wellness_app.controller;

import com.awtlaw.student_wellness_app.model.DBUtils;
import com.awtlaw.student_wellness_app.model.PasswordUtils;
import com.awtlaw.student_wellness_app.model.SceneSwitcher;
import com.awtlaw.student_wellness_app.model.Session;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LogInController {

    @FXML
    private TextField tf_stu_id;

    @FXML
    private PasswordField tf_password;

    @FXML
    private void handleLogin() {

        String studentId = tf_stu_id.getText().trim().toUpperCase();
        String password = tf_password.getText();

        if (studentId.isEmpty() || password.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Please enter student ID and password");
            return;
        }

        String sql = "SELECT user_id, password, user_name FROM users WHERE stu_id = ?";

        try (Connection conn = DBUtils.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, studentId);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    int user_id = rs.getInt("user_id");
                    String username = rs.getString("user_name");
                    String storedHash = rs.getString("password");

                    boolean match = PasswordUtils.verifyPassword(password, storedHash);

                    if (match) {

                        Session.setUser(user_id, username);

                        SceneSwitcher.switchScene(
                                tf_stu_id,
                                "/com/awtlaw/student_wellness_app/view/Dashboard.fxml",
                                "Dashboard"
                        );

                    } else {
                        showAlert(Alert.AlertType.ERROR, "Invalid credentials");
                        tf_password.clear();
                    }

                } else {
                    showAlert(Alert.AlertType.ERROR, "Invalid credentials");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Database error");
        }
    }

    private void loadDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/awtlaw/student_wellness_app/view/Dashboard.fxml")
            );

            Parent root = loader.load();

            Stage stage = (Stage) tf_stu_id.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Dashboard");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void goToSignUp(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/awtlaw/student_wellness_app/view/SignUp.fxml")
            );

            Parent root = loader.load();

            Stage stage = (Stage)
                    ((Node) event.getSource()).getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Sign Up");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setTitle("Log In");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}