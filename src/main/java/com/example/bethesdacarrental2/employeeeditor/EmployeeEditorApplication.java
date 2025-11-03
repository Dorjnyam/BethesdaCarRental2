package com.example.bethesdacarrental2.employeeeditor;

import com.example.bethesdacarrental2.HelloApplication;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class EmployeeEditorApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(EmployeeEditorApplication.class.getResource("/com/example/bethesdacarrental2/employee-editor.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 400, 180);
        stage.setTitle("Bethesda Car Rental - Employee Editor");
        stage.setScene(scene);
        stage.show();
    }
}
