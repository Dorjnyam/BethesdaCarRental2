package com.example.bethesdacarrental2.employeeeditor;

import com.example.bethesdacarrental2.models.Employee;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class EmployeeEditorController {
    @FXML
    private Button btnCancel;

    @FXML
    private Button btnOK;

    @FXML
    private TextField txtEmployeeNumber;

    @FXML
    private TextField txtFirstName;

    @FXML
    private TextField txtLastName;

    @FXML
    private TextField txtTitle;

    @FXML
    public void btnCancelClick(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/bethesdacarrental2/employees-view.fxml")));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void btnOKClick(ActionEvent event) {
        String employeeNumber = txtEmployeeNumber.getText();
        String firstName = txtFirstName.getText();
        String lastName = txtLastName.getText();
        String title = txtTitle.getText();

        if (employeeNumber.isEmpty() || firstName.isEmpty() || lastName.isEmpty() || title.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Null input warning");
            alert.setContentText("All fields must be filled. Check the inputs and try again.");
            alert.showAndWait();
            return;
        }

        Employee employee = new Employee();
        employee.setEmployeeNumber(employeeNumber);
        employee.setFirstName(firstName);
        employee.setLastName(lastName);
        employee.setTitle(title);

        List<Employee> employees = loadEmployees();
        employees.add(employee);
        saveEmployees(employees);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Employee Information");
        alert.setContentText("New employee " + firstName + " added.");
        alert.showAndWait();

        try {
            Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/bethesdacarrental2/employees-view.fxml")));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private List<Employee> loadEmployees() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("data/employees.dat"))) {
            return (List<Employee>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    private void saveEmployees(List<Employee> employees) {
        File dir = new File("data");
        if (!dir.exists()) {
            dir.mkdirs();
            System.out.println("Created 'data' directory");
        }
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("data/employees.dat"))) {
            oos.writeObject(employees);
            System.out.println("Employees saved successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
