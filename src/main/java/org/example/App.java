package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    public static void main(String[] args) {
        launch(args);
    }
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/view/mascotas.fxml"));
        Scene scene = new Scene(loader.load(), 900, 600);
        stage.setTitle("Mascotas del refugio");
        stage.setScene(scene);
        stage.show();
    }
}