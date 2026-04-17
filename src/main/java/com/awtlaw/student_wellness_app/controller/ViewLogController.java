

package com.awtlaw.student_wellness_app.controller;

import com.awtlaw.student_wellness_app.model.HealthLog;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class ViewLogController {

    @FXML
    private TableView<HealthLog> tableLogs;

    @FXML
    private TableColumn<HealthLog, String> colDate;

    @FXML
    private TableColumn<HealthLog, String> colMood;

    @FXML
    private TableColumn<HealthLog, String> colSleep;

    @FXML
    private TableColumn<HealthLog, String> colWater;

    @FXML
    private TableColumn<HealthLog, String> colExercise;

    @FXML
    private TableColumn<HealthLog, String> colWeather;

    @FXML
    public void initialize() {

        colDate.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getDate()));
        colMood.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getMood()));
        colSleep.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getSleepHours()));
        colWater.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getWaterIntake()));
        colExercise.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getExercise()));
        colWeather.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getWeather()));

        loadLogsFromDB();
        com.awtlaw.student_wellness_app.model.AppEventBus.subscribe(this::loadLogsFromDB);
    }

    private void loadLogsFromDB() {

        ObservableList<HealthLog> list = FXCollections.observableArrayList();

        String sql = "SELECT * FROM health_log WHERE user_id = ? ORDER BY log_date DESC";

        try (java.sql.Connection conn = com.awtlaw.student_wellness_app.model.DBUtils.getConnection();
             java.sql.PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, com.awtlaw.student_wellness_app.model.Session.getUserId());

            java.sql.ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                String date = rs.getDate("log_date").toString();
                String mood = rs.getString("mood"); // ✅ already string
                String sleep = rs.getInt("sleep_hours") + " hrs";
                String water = rs.getInt("water_intake") + " glasses";
                String exercise = rs.getString("exercise");

                String weather =
                        rs.getString("weather_condition") +
                                " (" + rs.getDouble("temperature") + "°C)";

                list.add(new HealthLog(date, mood, sleep, water, exercise, weather));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        tableLogs.setItems(list);
    }
}