package com.example.bethesdacarrental2.employees;

import com.example.bethesdacarrental2.HelloApplication;
import com.example.bethesdacarrental2.employeeeditor.EmployeeEditorApplication;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class EmployeesApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(EmployeesApplication.class.getResource("/com/example/bethesdacarrental2/employees-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 400, 300);
        stage.setTitle("Bethesda Car Rental - Employees");
        stage.setScene(scene);
        stage.show();
    }
}
