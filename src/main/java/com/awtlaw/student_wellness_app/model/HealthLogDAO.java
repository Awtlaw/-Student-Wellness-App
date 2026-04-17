package com.awtlaw.student_wellness_app.model;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class HealthLogDAO {

    public static void saveHealthLog(
            int userId,
            String mood,
            int sleepHours,
            int waterIntake,
            String exercise,
            String city,
            double temperature,
            String weatherCondition
    ) throws Exception {

        String sql = """
                INSERT INTO health_log
                (user_id, log_date, mood, sleep_hours, water_intake, exercise, city,temperature, weather_condition)
                VALUES (?, CURDATE(), ?, ?, ?, ?, ?,?,? )
                """;

        try (Connection conn = DBUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, convertMood(mood));
            ps.setInt(3, sleepHours);
            ps.setInt(4, waterIntake);
            ps.setString(5, exercise);
            ps.setString(6, city);
            ps.setDouble(7, temperature);
            ps.setString(8, weatherCondition);

            ps.executeUpdate();
        }
    }

    // convert mood → numeric for charts
    private static int convertMood(String mood) {
        return switch (mood) {
            case "Happy" -> 5;
            case "Good" -> 4;
            case "Neutral" -> 3;
            case "Stressed" -> 2;
            case "Sad" -> 1;
            default -> 3;
        };
    }
}