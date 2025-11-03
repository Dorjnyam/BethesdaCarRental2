package com.example.bethesdacarrental2.updaterentalorder;

import com.example.bethesdacarrental2.HelloApplication;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class UpdateRentalOrderApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(UpdateRentalOrderApplication.class.getResource("/com/example/bethesdacarrental2/update-rental-order.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 720, 560);
        stage.setTitle("Bethesda Car Rental - Update Rental Order");
        stage.setScene(scene);
        stage.show();
    }
}
