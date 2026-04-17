
package com.awtlaw.student_wellness_app.model;

public class HealthLog {

    private String date;
    private String mood;
    private String sleepHours;
    private String waterIntake;
    private String exercise;
    private String weather;

    public HealthLog(String date, String mood, String sleepHours,
                     String waterIntake, String exercise, String weather) {
        this.date = date;
        this.mood = mood;
        this.sleepHours = sleepHours;
        this.waterIntake = waterIntake;
        this.exercise = exercise;
        this.weather = weather;
    }

    public String getDate() { return date; }
    public String getMood() { return mood; }
    public String getSleepHours() { return sleepHours; }
    public String getWaterIntake() { return waterIntake; }
    public String getExercise() { return exercise; }
    public String getWeather() { return weather; }
}