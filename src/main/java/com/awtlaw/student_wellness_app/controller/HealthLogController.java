package com.awtlaw.student_wellness_app.controller;

import com.awtlaw.student_wellness_app.model.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;

public class HealthLogController {

    @FXML
    private ComboBox<String> moodBox;

    @FXML
    private TextField sleepField;

    @FXML
    private TextField waterField;

    @FXML
    private TextField exerciseField;

    @FXML
    private TextField cityField;
    @FXML
    private Button saveBtn;

    @FXML
    public void initialize() {

        moodBox.getItems().addAll(
                "Happy",
                "Good",
                "Neutral",
                "Stressed",
                "Sad"
        );

        moodBox.setValue("Neutral"); // default value
        allowOnlyNumbers(sleepField);
        allowOnlyNumbers(waterField);
    }

    @FXML
    private void handleSave() {

        try {
            String mood = moodBox.getValue();
            String exercise = exerciseField.getText().trim();
            String city = cityField.getText().trim();

            if (mood == null || exercise.isEmpty() || city.isEmpty()) {
                showError("All fields are required");
                return;
            }

            int sleepHours = Integer.parseInt(sleepField.getText().trim());
            int waterIntake = Integer.parseInt(waterField.getText().trim());

            // ✅ Disable button BEFORE starting thread
            saveBtn.setDisable(true);
            saveBtn.setText("Saving...");

            // ✅ PUT YOUR THREAD RIGHT HERE 👇
            new Thread(() -> {

                try {
                    WeatherData weather = WeatherService.getWeather(city);

                    HealthLogDAO.saveHealthLog(
                            Session.getUserId(),
                            mood,
                            sleepHours,
                            waterIntake,
                            exercise,
                            city,
                            weather.getTemperature(),
                            weather.getCondition()
                    );

                    javafx.application.Platform.runLater(() -> {
                        showInfo("Health log saved successfully!");
                        saveBtn.setDisable(false);
                        saveBtn.setText("Save Entry");
                        clearForm();
                        AppEventBus.notifyUpdate();
                    });

                } catch (Exception e) {
                    e.printStackTrace();

                    javafx.application.Platform.runLater(() -> {
                        //showError("Failed to save health log");
                        showError("Error: " + e.getMessage());
                        saveBtn.setDisable(false);
                        saveBtn.setText("Save Entry");
                    });
                }

            }).start();

        } catch (NumberFormatException e) {
            showError("Sleep and Water must be numbers");
        }
    }

    @FXML
    private void goBack(ActionEvent event) {
        SceneSwitcher.switchScene(
                (javafx.scene.Node) event.getSource(),
                "/com/awtlaw/student_wellness_app/view/Dashboard.fxml",
                "Dashboard"
        );
    }

    // ----------------------------
    // Utility methods
    // ----------------------------
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Validation Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    private void allowOnlyNumbers(TextField field) {
        field.textProperty().addListener((obs, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                field.setText(oldValue); // revert invalid input
            }
        });
    }
    private void clearForm() {
        moodBox.setValue("Neutral");
        sleepField.clear();
        waterField.clear();
        exerciseField.clear();
        cityField.clear();
    }
}