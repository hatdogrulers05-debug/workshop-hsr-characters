package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/primary.fxml"));
        stage.setScene(new Scene(loader.load(), 400, 300));
        stage.setTitle("Supabase Desktop Hub");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}