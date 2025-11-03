package com.example.bethesdacarrental2.vehicles;

import com.example.bethesdacarrental2.HelloApplication;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class VehiclesApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                VehiclesApplication.class.getResource("/com/example/bethesdacarrental2/vehicles-view.fxml")
        );
        Scene scene = new Scene(fxmlLoader.load(), 900, 600);
        stage.setTitle("Bethesda Car Rental - Vehicles");
//        stage.setMaximized(true);
        stage.setScene(scene);
        stage.show();
    }
}