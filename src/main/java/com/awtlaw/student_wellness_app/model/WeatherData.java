package com.awtlaw.student_wellness_app.model;

public class WeatherData {

    private double temperature;
    private String condition;

    public WeatherData(double temperature, String condition) {
        this.temperature = temperature;
        this.condition = condition;
    }

    public double getTemperature() {
        return temperature;
    }

    public String getCondition() {
        return condition;
    }
}
