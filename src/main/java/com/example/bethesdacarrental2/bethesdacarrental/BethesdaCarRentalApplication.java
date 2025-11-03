package com.example.bethesdacarrental2.bethesdacarrental;

import com.example.bethesdacarrental2.HelloApplication;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class BethesdaCarRentalApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(BethesdaCarRentalApplication.class.getResource("/com/example/bethesdacarrental2/main-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 800, 300);
        stage.setX(100);
        stage.setY(200);
        stage.setTitle("Bethesda Car Rental");
        stage.setScene(scene);
        stage.show();
    }
}
