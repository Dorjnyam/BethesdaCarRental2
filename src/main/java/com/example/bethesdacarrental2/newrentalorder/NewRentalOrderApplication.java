package com.example.bethesdacarrental2.newrentalorder;

import com.example.bethesdacarrental2.HelloApplication;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class NewRentalOrderApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(NewRentalOrderApplication.class.getResource("/com/example/bethesdacarrental2/new-rental-order.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 720, 560);
        stage.setTitle("Bethesda Car Rental - New Rental Order");
        stage.setScene(scene);
        stage.show();
    }
}
