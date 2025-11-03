package com.example.bethesdacarrental2.vehicles;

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
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.URL;
import java.util.*;
import java.util.stream.Collectors;

public class VehiclesController implements Initializable {

    @FXML private Button btnClose;
    @FXML private Button btnNewVehicle;
    @FXML private TableColumn<Vehicle, String> colTagNumber;
    @FXML private TableColumn<Vehicle, String> colMake;
    @FXML private TableColumn<Vehicle, String> colModel;
    @FXML private TableColumn<Vehicle, Integer> colDoors;
    @FXML private TableColumn<Vehicle, Integer> colPassengers;
    @FXML private TableColumn<Vehicle, VehicleCondition> colCondition;
    @FXML private TableColumn<Vehicle, VehicleCategories> colCategory;
    @FXML private TableColumn<Vehicle, VehicleAvailabilities> colAvailability;
    @FXML private TableView<Vehicle> lvwVehicles;
    @FXML private ImageView pbxVehicle;
    @FXML private TreeView<String> tvwVehicles;

    private List<Vehicle> allVehicles = new ArrayList<>();

    @FXML
    public void btnCloseClick(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/bethesdacarrental2/main-view.fxml")));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    @FXML
    public void btnNewVehicleClick(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/bethesdacarrental2/vehicle-editor.fxml")));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colTagNumber.setCellValueFactory(new PropertyValueFactory<>("TagNumber"));
        colMake.setCellValueFactory(new PropertyValueFactory<>("Make"));
        colModel.setCellValueFactory(new PropertyValueFactory<>("Model"));
        colDoors.setCellValueFactory(new PropertyValueFactory<>("Doors"));
        colPassengers.setCellValueFactory(new PropertyValueFactory<>("Passengers"));
        colCondition.setCellValueFactory(new PropertyValueFactory<>("Condition"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("Category"));
        colAvailability.setCellValueFactory(new PropertyValueFactory<>("Availability"));

        allVehicles = loadVehicle();
        lvwVehicles.getItems().addAll(allVehicles);

        TreeItem<String> rootItem = new TreeItem<>("Bethesda Car Rental");
        TreeItem<String> catNode = new TreeItem<>("Categories");
        TreeItem<String> availNode = new TreeItem<>("Availabilities");
        rootItem.getChildren().addAll(catNode, availNode);

        for (VehicleCategories c : VehicleCategories.values()) {
            catNode.getChildren().add(new TreeItem<>(c.toString()));
        }
        for (VehicleAvailabilities a : VehicleAvailabilities.values()) {
            availNode.getChildren().add(new TreeItem<>(a.toString()));
        }

        rootItem.setExpanded(true);
        catNode.setExpanded(true);
        availNode.setExpanded(true);
        tvwVehicles.setRoot(rootItem);

        tvwVehicles.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal == null) return;

            String selected = newVal.getValue();
            List<Vehicle> filtered;

            switch (selected) {
                case "Bethesda Car Rental":
                case "Categories":
                case "Availabilities":
                    filtered = new ArrayList<>(allVehicles);
                    break;
                default:
                    boolean isCategory = Arrays.stream(VehicleCategories.values())
                            .anyMatch(e -> e.toString().equals(selected));
                    if (isCategory) {
                        filtered = allVehicles.stream()
                                .filter(v -> v.getCategory().toString().equals(selected))
                                .collect(Collectors.toList());
                    } else {
                        filtered = allVehicles.stream()
                                .filter(v -> v.getAvailability().toString().equals(selected))
                                .collect(Collectors.toList());
                    }
                    break;
            }

            lvwVehicles.getItems().setAll(filtered);

            if (!filtered.isEmpty()) {
                lvwVehicles.getSelectionModel().selectFirst();
                showVehicleImage(lvwVehicles.getSelectionModel().getSelectedItem());
            } else {
                pbxVehicle.setImage(null);
            }
        });

        if (!allVehicles.isEmpty()) {
            lvwVehicles.getSelectionModel().selectFirst();
            showVehicleImage(lvwVehicles.getSelectionModel().getSelectedItem());
        }

        lvwVehicles.getSelectionModel().selectedItemProperty().addListener((obs, oldV, newV) -> showVehicleImage(newV));
    }

    private void showVehicleImage(Vehicle v) {
        if (v != null && v.getImagePath() != null && !v.getImagePath().isEmpty()) {
            File file = new File(v.getImagePath());
            if (file.exists()) pbxVehicle.setImage(new Image(file.toURI().toString()));
            else pbxVehicle.setImage(null);
        } else {
            pbxVehicle.setImage(null);
        }
    }

    private List<Vehicle> loadVehicle() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("data/vehicles.dat"))) {
            return (List<Vehicle>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
