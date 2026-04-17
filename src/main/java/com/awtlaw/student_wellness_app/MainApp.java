package com.awtlaw.student_wellness_app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Objects;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {

        Parent root = FXMLLoader.load(
                Objects.requireNonNull(getClass().getResource("/com/awtlaw/student_wellness_app/view/LogIn.fxml"))
                //Objects.requireNonNull(getClass().getResource("/com/awtlaw/student_wellness_app/view/SignUp.fxml"))
        );

        stage.setTitle("Student Wellness App");
        stage.setScene(new Scene(root));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}