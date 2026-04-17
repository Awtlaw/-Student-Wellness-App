package com.awtlaw.student_wellness_app.controller;

import com.awtlaw.student_wellness_app.model.AppEventBus;
import com.awtlaw.student_wellness_app.model.SceneSwitcher;
import com.awtlaw.student_wellness_app.model.Session;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;
import javafx.scene.control.Label;

public class DashboardController {

   // @FXML
    //private Label lbl_welcome;

    @FXML
    private StackPane contentArea;   // center panel where pages load

    // ================= INITIAL PAGE =================

    @FXML
    public void initialize() {
        loadPage("Home.fxml");
    }

    // ================= PAGE LOADER =================
    private Node homePage;
    private Node logPage;
    private Node viewPage;
    private Node analyticsPage;
    private void loadPage(String page) {

        try {
            Node node;

            switch (page) {

                case "Home.fxml":
                    if (homePage == null) {
                        homePage = loadFXML("/com/awtlaw/student_wellness_app/view/Home.fxml");
                    }
                    node = homePage;
                    break;

                case "HealthLog.fxml":
                    if (logPage == null) {
                        logPage = FXMLLoader.load(getClass().getResource("/com/awtlaw/student_wellness_app/view/HealthLog.fxml"));
                    }
                    node = logPage;
                    break;

                case "ViewLog.fxml":
                    if (viewPage == null) {
                        viewPage = FXMLLoader.load(getClass().getResource("/com/awtlaw/student_wellness_app/view/ViewLog.fxml"));
                    }
                    node = viewPage;
                    break;

                case "Analytics.fxml":
                    if (analyticsPage == null) {
                        analyticsPage = FXMLLoader.load(getClass().getResource("/com/awtlaw/student_wellness_app/view/Analytics.fxml"));
                    }
                    node = analyticsPage;
                    break;

                default:
                    return;
            }

            contentArea.getChildren().setAll(node);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= SIDEBAR BUTTONS =================

    @FXML
    private void loadHome(ActionEvent event) {
        loadPage("Home.fxml");
    }

    @FXML
    private void loadHealthLog(ActionEvent event) {
        loadPage("HealthLog.fxml");
    }

    @FXML
    private void loadViewLogs(ActionEvent event) {
        loadPage("ViewLog.fxml");
    }

    @FXML
    private void loadAnalytics(ActionEvent event) {
        loadPage("Analytics.fxml");

        // force refresh after switching
        AppEventBus.notifyUpdate();
    }

    // ================= LOGOUT =================

    @FXML
    private void handleLogout(ActionEvent event) {

        SceneSwitcher.switchScene(
                (Node) event.getSource(),
                "/com/awtlaw/student_wellness_app/view/LogIn.fxml",
                "Login"
        );
    }
    private Node loadFXML(String path) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(path));
            return loader.load();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}