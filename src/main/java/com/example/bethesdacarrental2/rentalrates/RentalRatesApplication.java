package com.example.bethesdacarrental2.rentalrates;

import com.example.bethesdacarrental2.HelloApplication;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class RentalRatesApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                RentalRatesApplication.class.getResource("/com/example/bethesdacarrental2/rental-rates.fxml")
        );
        Scene scene = new Scene(fxmlLoader.load(), 400, 220);
        scene.getStylesheets().add(getClass().getResource("/table-style.css").toExternalForm());

        stage.setTitle("Bethesda Car Rental - Rental Rates");
        stage.setScene(scene);
        stage.show();
    }
}
