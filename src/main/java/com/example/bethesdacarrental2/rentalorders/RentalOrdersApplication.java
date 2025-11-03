package com.example.bethesdacarrental2.rentalorders;

import com.example.bethesdacarrental2.HelloApplication;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class RentalOrdersApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(RentalOrdersApplication.class.getResource("/com/example/bethesdacarrental2/rental-orders.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1400, 300);
        stage.setTitle("Bethesda Car Rental - Rental Orders");
        stage.setScene(scene);
        stage.show();
    }
}
