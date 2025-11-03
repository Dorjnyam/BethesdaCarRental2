package com.example.bethesdacarrental2.vehicleeditor;

import com.example.bethesdacarrental2.models.Vehicle;
import com.example.bethesdacarrental2.models.enums.VehicleAvailabilities;
import com.example.bethesdacarrental2.models.enums.VehicleCategories;
import com.example.bethesdacarrental2.models.enums.VehicleCondition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.*;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.ResourceBundle;

public class VehicleEditorController implements Initializable {

    @FXML
    private Button btnClose;
    @FXML
    private Button btnSelectPicture;
    @FXML
    private Button btnSubmit;
    @FXML
    private ComboBox<VehicleAvailabilities> cbxAvailabilities;
    @FXML
    private ComboBox<VehicleCategories> cbxCategories;
    @FXML
    private ComboBox<VehicleCondition> cbxCondition;
    @FXML
    private Label lblPictureName;
    @FXML
    private ImageView pbxVehicle;
    @FXML
    private TextField txtDoors;
    @FXML
    private TextField txtMake;
    @FXML
    private TextField txtModel;
    @FXML
    private TextField txtPassengers;
    @FXML
    private TextField txtTagNumber;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        cbxCondition.getItems().setAll(VehicleCondition.values());
        cbxCondition.getSelectionModel().selectFirst();
        cbxAvailabilities.getItems().setAll(VehicleAvailabilities.values());
        cbxAvailabilities.getSelectionModel().selectFirst();
        cbxCategories.getItems().setAll(VehicleCategories.values());
        cbxCategories.getSelectionModel().selectFirst();
    }

    @FXML
    public void btnCloseClick(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/bethesdacarrental2/vehicles-view.fxml")));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    @FXML
    public void btnSelectPictureClick(ActionEvent event){
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif", "*.bmp")
        );
        File selectedFile = fileChooser.showOpenDialog(btnSelectPicture.getScene().getWindow());
        if (selectedFile != null) {
            Image image = new Image(selectedFile.toURI().toString());
            pbxVehicle.setImage(image);
            pbxVehicle.setPreserveRatio(true);
            pbxVehicle.setSmooth(true);
            lblPictureName.setText(selectedFile.getAbsolutePath());
            System.out.println(selectedFile.getAbsoluteFile());
        }
    }

    @FXML
    public void btnSubmitClick(ActionEvent event) {
        try {
            String tagNumber = txtTagNumber.getText().trim();
            String make = txtMake.getText().trim();
            String model = txtModel.getText().trim();
            int doors = Integer.parseInt(txtDoors.getText().trim());
            int passengers = Integer.parseInt(txtPassengers.getText().trim());
            VehicleCondition condition = cbxCondition.getSelectionModel().getSelectedItem();
            VehicleCategories category = cbxCategories.getSelectionModel().getSelectedItem();
            VehicleAvailabilities availability = cbxAvailabilities.getSelectionModel().getSelectedItem();
            String imagePath = lblPictureName.getText();

            if (tagNumber.isEmpty() || make.isEmpty() || model.isEmpty() || doors <= 0 || passengers <= 0 || imagePath == null || imagePath.isEmpty() || imagePath.equals("Picture Name")) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Null input warning");
                alert.setContentText("All fields must be filled. Check the inputs and try again.");
                alert.showAndWait();
                return;
            }

            Vehicle vehicle = new Vehicle(tagNumber, make, model, doors, passengers, condition, category, availability, imagePath);

            List<Vehicle> vehicles = loadVehicles();
            vehicles.add(vehicle);

            saveVehicles(vehicles);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Vehicle Information");
            alert.setContentText("New vehicle " + make + " " + model + " added successfully.");
            alert.showAndWait();

            Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/bethesdacarrental2/vehicles-view.fxml")));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();

        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Input Error");
            alert.setContentText("Doors and Passengers must be valid numbers.");
            alert.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private List<Vehicle> loadVehicles() {
        File file = new File("data/vehicles.dat");
        if (!file.exists()) return new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Vehicle>) ois.readObject();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    private void saveVehicles(List<Vehicle> vehicles) {
        File dir = new File("data");
        if (!dir.exists()) dir.mkdirs();

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("data/vehicles.dat"))) {
            oos.writeObject(vehicles);
            System.out.println("Vehicles saved successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
