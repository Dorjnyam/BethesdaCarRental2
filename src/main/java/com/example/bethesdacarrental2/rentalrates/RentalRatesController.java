package com.example.bethesdacarrental2.rentalrates;

import com.example.bethesdacarrental2.models.RentalRates;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class RentalRatesController implements Initializable {
    @FXML
    private TableView<RentalRates> lvwRentalRates;

    @FXML
    private TableColumn<RentalRates, String> tbcCategory;

    @FXML
    private TableColumn<RentalRates, Double> tbcDaily;

    @FXML
    private TableColumn<RentalRates, Double> tbcMonthly;

    @FXML
    private TableColumn<RentalRates, Double> tbcWeekend;

    @FXML
    private TableColumn<RentalRates, Double> tbcWeekly;

    ObservableList<RentalRates> list = FXCollections.observableArrayList(
            new RentalRates("Economy", 35.95, 32.75, 28.95, 24.95),
            new RentalRates("Compact", 39.95, 35.75, 32.95, 28.95),
            new RentalRates("Standard", 45.95, 39.75, 35.95, 32.95),
            new RentalRates("Full Size", 49.95, 42.75, 38.95, 35.95),
            new RentalRates("Mini Van", 55.95, 50.75, 45.95, 42.95),
            new RentalRates("SUV", 55.95, 50.75, 45.95, 42.95),
            new RentalRates("Truck", 42.75, 38.75, 35.95, 32.95),
            new RentalRates("Van", 69.95, 62.75, 55.95, 52.95)
    );

    public ObservableList<RentalRates> getRatesList() {
        return list;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        tbcCategory.setCellValueFactory(new PropertyValueFactory<RentalRates, String>("Category"));
        tbcDaily.setCellValueFactory(new PropertyValueFactory<RentalRates, Double>("Daily"));
        tbcWeekly.setCellValueFactory(new PropertyValueFactory<RentalRates, Double>("Weekly"));
        tbcMonthly.setCellValueFactory(new PropertyValueFactory<RentalRates, Double>("Monthly"));
        tbcWeekend.setCellValueFactory(new PropertyValueFactory<RentalRates, Double>("Weekend"));

        lvwRentalRates.setItems(list);
    }
}
