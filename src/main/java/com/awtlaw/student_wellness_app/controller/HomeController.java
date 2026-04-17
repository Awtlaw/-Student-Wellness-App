package com.awtlaw.student_wellness_app.controller;

import com.awtlaw.student_wellness_app.model.Session;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HomeController {

    @FXML
    private Label lbl_welcome;

    @FXML
    public void initialize() {

        // Show username on dashboard
        if (Session.isLoggedIn()) {
            lbl_welcome.setText("Welcome back, " + Session.getUsername());
        }

    }
}