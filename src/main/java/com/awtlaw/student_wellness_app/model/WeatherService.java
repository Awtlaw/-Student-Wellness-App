package com.awtlaw.student_wellness_app.model;

import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import org.json.JSONObject;

public class WeatherService {

    private static final String API_KEY = "ed2fa05c31f153c7699526023e33ffa9";

    public static WeatherData getWeather(String city) {

        try {
            String encodedCity = URLEncoder.encode(city, StandardCharsets.UTF_8);

            String urlString =
                    "https://api.openweathermap.org/data/2.5/weather?q="
                            + encodedCity
                            + "&appid=" + API_KEY
                            + "&units=metric";

            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.connect();

            // ✅ Handle bad responses
            if (conn.getResponseCode() != 200) {
                return new WeatherData(0, "Unavailable");
            }

            Scanner scanner = new Scanner(conn.getInputStream());

            StringBuilder response = new StringBuilder();
            while (scanner.hasNext()) {
                response.append(scanner.nextLine());
            }
            scanner.close();

            JSONObject json = new JSONObject(response.toString());

            double temp = json.getJSONObject("main").getDouble("temp");
            String condition = json
                    .getJSONArray("weather")
                    .getJSONObject(0)
                    .getString("main");

            return new WeatherData(temp, condition);

        } catch (Exception e) {
            e.printStackTrace();
            return new WeatherData(0, "Unknown");
        }
    }
}