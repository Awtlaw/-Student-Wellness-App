package com.awtlaw.student_wellness_app.controller;

import com.awtlaw.student_wellness_app.model.AppEventBus;
import javafx.fxml.FXML;
import javafx.scene.chart.*;
import com.awtlaw.student_wellness_app.model.DBUtils;
import com.awtlaw.student_wellness_app.model.Session;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AnalyticsController {

    @FXML
    private BarChart<String, Number> moodWeatherChart;

    @FXML
    private LineChart<String, Number> sleepChart;

    @FXML
    private BarChart<String, Number> waterChart;

    @FXML
    private LineChart<String, Number> activityChart;

    @FXML
    public void initialize() {
        loadMoodData();
        loadSleepData();
        loadWaterData();
        loadActivityData();
        loadMoodWeatherData();
        AppEventBus.subscribe(this::refreshData);
    }

    // ================= MOOD =================
    private void loadMoodData() {

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Mood Score");

        String sql =
               " SELECT log_date, mood" +
                "FROM health_log" +
               " WHERE user_id = ?" +
               " ORDER BY log_date";

        try (Connection conn = DBUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, Session.getUserId());

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                series.getData().add(
                        new XYChart.Data<>(
                                rs.getDate("log_date").toString(),
                                rs.getInt("mood")
                        )
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        moodWeatherChart.getData().add(series);
    }

    // ================= SLEEP =================
    private void loadSleepData() {

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Sleep Hours");

        String sql =
                "SELECT log_date, sleep_hours" +
                "FROM health_log" +
                "WHERE user_id = ?" +
               " ORDER BY log_date";

        try (Connection conn = DBUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, Session.getUserId());

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                series.getData().add(
                        new XYChart.Data<>(
                                rs.getDate("log_date").toString(),
                                rs.getDouble("sleep_hours")
                        )
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        sleepChart.getData().add(series);
    }

    // ================= WATER =================
    private void loadWaterData() {

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Water Intake");

        String sql = """
                SELECT log_date, water_intake
                FROM health_log
                WHERE user_id = ?
                ORDER BY log_date
                """;

        try (Connection conn = DBUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, Session.getUserId());

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                series.getData().add(
                        new XYChart.Data<>(
                                rs.getDate("log_date").toString(),
                                rs.getInt("water_intake")
                        )
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        waterChart.getData().add(series);
    }

    // ================= ACTIVITY =================
    private void loadActivityData() {

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Exercise Minutes");

        String sql = "SELECT log_date, exercise FROM health_log WHERE user_id = ? ORDER BY log_date";

        try (Connection conn = DBUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, Session.getUserId());
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                int minutes = extractMinutes(rs.getString("exercise"));

                series.getData().add(
                        new XYChart.Data<>(
                                rs.getDate("log_date").toString(),
                                minutes
                        )
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        activityChart.getData().add(series);
    }
    public void refreshData() {

        moodWeatherChart.getData().clear();
        sleepChart.getData().clear();
        waterChart.getData().clear();
        activityChart.getData().clear();

        loadMoodData();
        loadSleepData();
        loadWaterData();
        loadActivityData();
        loadMoodWeatherData();
    }

    // helper
    private int extractMinutes(String exercise) {
        try {
            return Integer.parseInt(exercise.replaceAll("[^0-9]", ""));
        } catch (Exception e) {
            return 0;
        }
    }
    private void loadMoodWeatherData() {

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Avg Mood by Weather");

        String sql =
                "SELECT weather_condition, AVG(mood) AS avg_mood " +
                        "FROM health_log " +
                        "WHERE user_id = ? " +
                        "GROUP BY weather_condition";

        try (Connection conn = DBUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, Session.getUserId());

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                series.getData().add(
                        new XYChart.Data<>(
                                rs.getString("weather_condition"),
                                rs.getDouble("avg_mood")
                        )
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        moodWeatherChart.getData().add(series);
    }
}