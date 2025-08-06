package com.yourcompany.faciallogin;

import java.io.IOException;
import java.net.URL;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        URL fxmlLocation = getClass().getResource("login.fxml");
        FXMLLoader fxmlLoader = new FXMLLoader(fxmlLocation);

        Parent root = fxmlLoader.load();
        Scene scene = new Scene(root, 800, 650);
        stage.setTitle("Facial Login");
        stage.setScene(scene);

        LoginController controller = fxmlLoader.getController();
        stage.setOnCloseRequest(event -> controller.stopCamera());

        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
