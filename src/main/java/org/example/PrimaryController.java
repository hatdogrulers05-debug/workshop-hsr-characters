package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import java.sql.Connection;

public class PrimaryController {

    @FXML private Label statusLabel;

    @FXML
    private void onConnectClick(ActionEvent event) {
        try (Connection conn = DB.connect()) {
            if (conn != null && !conn.isClosed()) {
                statusLabel.setText("Success! Loading Dashboard...");

                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/secondary.fxml"));
                stage.setScene(new Scene(loader.load()));
            }
        } catch (Exception e) {
            statusLabel.setText("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
