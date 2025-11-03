package com.example.bethesdacarrental2.vehicleeditor;

import com.example.bethesdacarrental2.HelloApplication;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class VehicleEditorApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(VehicleEditorApplication.class.getResource("/com/example/bethesdacarrental2/vehicle-editor.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 800, 400);
        stage.setTitle("Bethesda Car Rental - Vehicle");
        stage.setScene(scene);
        stage.show();
    }
}
