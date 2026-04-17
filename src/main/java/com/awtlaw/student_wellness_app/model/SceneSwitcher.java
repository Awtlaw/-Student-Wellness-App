package com.awtlaw.student_wellness_app.model;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
public class SceneSwitcher {

    public static void switchScene(Node node, String fxml, String title) {
        try {
            Parent root = FXMLLoader.load(
                    SceneSwitcher.class.getResource(fxml)
            );

            Stage stage = (Stage) node.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle(title);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}