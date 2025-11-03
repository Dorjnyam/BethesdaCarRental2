package com.example.bethesdacarrental2.rentalorders;

import com.example.bethesdacarrental2.models.RentalOrders;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.ResourceBundle;

public class RentalOrdersController implements Initializable {
    @FXML
    private Button btnClose;
    @FXML
    private Button btnNewRentalOrder;
    @FXML
    private Button btnUpdateRentalOrder;
    @FXML
    private TableColumn<RentalOrders, String> colCustomerAddress;
    @FXML
    private TableColumn<RentalOrders, String> colCustomerCity;
    @FXML
    private TableColumn<RentalOrders, String> colCustomerFirstName;
    @FXML
    private TableColumn<RentalOrders, String> colCustomerLastName;
    @FXML
    private TableColumn<RentalOrders, String> colCustomerState;
    @FXML
    private TableColumn<RentalOrders, String> colCustomerZIPCode;
    @FXML
    private TableColumn<RentalOrders, Integer> colDaysTotal;
    @FXML
    private TableColumn<RentalOrders, String> colEmployee;
    @FXML
    private TableColumn<RentalOrders, Double> colMileageEnd;
    @FXML
    private TableColumn<RentalOrders, Double> colMileageStart;
    @FXML
    private TableColumn<RentalOrders, String> colOrderStatus;
    @FXML
    private TableColumn<RentalOrders, Double> colOrderTotal;
    @FXML
    private TableColumn<RentalOrders, LocalDate> colProcessedDate;
    @FXML
    private TableColumn<RentalOrders, Double> colRateApplied;
    @FXML
    private TableColumn<RentalOrders, Integer> colReceiptOrderNumber;
    @FXML
    private TableColumn<RentalOrders, LocalDate> colRentEndDate;
    @FXML
    private TableColumn<RentalOrders, LocalDate> colRentStartDate;
    @FXML
    private TableColumn<RentalOrders, Double> colSubTotal;
    @FXML
    private TableColumn<RentalOrders, String> colTank;
    @FXML
    private TableColumn<RentalOrders, Double> colTaxAmount;
    @FXML
    private TableColumn<RentalOrders, Double> colTaxRate;
    @FXML
    private TableColumn<RentalOrders, Double> colTotalMileage;
    @FXML
    private TableColumn<RentalOrders, String> colVehicle;
    @FXML
    private TableColumn<RentalOrders, String> colVehicleCondition;
    @FXML
    private TableView<RentalOrders> lvwRentalOrders;

    private ObservableList<RentalOrders> rentalOrdersList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        setupTableColumns();


        loadRentalOrders();


        lvwRentalOrders.setItems(rentalOrdersList);


        lvwRentalOrders.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);


        lvwRentalOrders.setRowFactory(tv -> {
            TableRow<RentalOrders> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (event.getClickCount() == 2 && (!row.isEmpty())) {
                    RentalOrders selectedOrder = row.getItem();
                    openUpdateOrderWithData(selectedOrder);
                }
            });
            return row;
        });
    }

    private void setupTableColumns() {

        colReceiptOrderNumber.setCellValueFactory(new PropertyValueFactory<>("receipt"));
        colProcessedDate.setCellValueFactory(new PropertyValueFactory<>("dateProcessed"));


        colEmployee.setCellValueFactory(cellData -> {
            if (cellData.getValue().getEmployee() != null) {
                String empName = cellData.getValue().getEmployee().getFirstName() + " " +
                        cellData.getValue().getEmployee().getLastName();
                return new javafx.beans.property.SimpleStringProperty(empName);
            }
            return new javafx.beans.property.SimpleStringProperty("N/A");
        });


        colCustomerFirstName.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        colCustomerLastName.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        colCustomerAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
        colCustomerCity.setCellValueFactory(cellData -> {

            return new javafx.beans.property.SimpleStringProperty("");
        });
        colCustomerState.setCellValueFactory(cellData -> {
            if (cellData.getValue().getState() != null) {
                return new javafx.beans.property.SimpleStringProperty(cellData.getValue().getState().toString());
            }
            return new javafx.beans.property.SimpleStringProperty("");
        });
        colCustomerZIPCode.setCellValueFactory(new PropertyValueFactory<>("zipCode"));


        colVehicle.setCellValueFactory(cellData -> {
            if (cellData.getValue().getVehicle() != null) {
                String vehicleInfo = cellData.getValue().getVehicle().getMake() + " " +
                        cellData.getValue().getVehicle().getModel();
                return new javafx.beans.property.SimpleStringProperty(vehicleInfo);
            }
            return new javafx.beans.property.SimpleStringProperty("N/A");
        });


        colVehicleCondition.setCellValueFactory(cellData -> {
            if (cellData.getValue().getVehicle() != null) {
                return new javafx.beans.property.SimpleStringProperty(
                        cellData.getValue().getVehicle().getCondition().toString());
            }
            return new javafx.beans.property.SimpleStringProperty("");
        });


        colTank.setCellValueFactory(cellData -> {
            if (cellData.getValue().getTank() != null) {
                return new javafx.beans.property.SimpleStringProperty(cellData.getValue().getTank().toString());
            }
            return new javafx.beans.property.SimpleStringProperty("");
        });


        colMileageStart.setCellValueFactory(new PropertyValueFactory<>("mileageStart"));
        colMileageEnd.setCellValueFactory(new PropertyValueFactory<>("mileageEnd"));
        colTotalMileage.setCellValueFactory(new PropertyValueFactory<>("mileageTotal"));


        colRentStartDate.setCellValueFactory(new PropertyValueFactory<>("rentDateStart"));
        colRentEndDate.setCellValueFactory(new PropertyValueFactory<>("rentDateEnd"));
        colDaysTotal.setCellValueFactory(new PropertyValueFactory<>("totalDate"));


        colRateApplied.setCellValueFactory(cellData -> {
            if (cellData.getValue().getRateApplied() != null) {
                return new javafx.beans.property.SimpleDoubleProperty(
                        cellData.getValue().getRateApplied().getDaily()).asObject();
            }
            return new javafx.beans.property.SimpleDoubleProperty(0.0).asObject();
        });


        colSubTotal.setCellValueFactory(new PropertyValueFactory<>("subTotal"));
        colTaxRate.setCellValueFactory(new PropertyValueFactory<>("taxRate"));
        colTaxAmount.setCellValueFactory(new PropertyValueFactory<>("taxAmount"));
        colOrderTotal.setCellValueFactory(new PropertyValueFactory<>("orderTotal"));


        colOrderStatus.setCellValueFactory(cellData -> {
            if (cellData.getValue().getOrderStatus() != null) {
                return new javafx.beans.property.SimpleStringProperty(
                        cellData.getValue().getOrderStatus().toString());
            }
            return new javafx.beans.property.SimpleStringProperty("");
        });


        formatCurrencyColumn(colMileageStart);
        formatCurrencyColumn(colMileageEnd);
        formatCurrencyColumn(colTotalMileage);
        formatCurrencyColumn(colRateApplied);
        formatCurrencyColumn(colSubTotal);
        formatCurrencyColumn(colTaxRate);
        formatCurrencyColumn(colTaxAmount);
        formatCurrencyColumn(colOrderTotal);
    }

    private void formatCurrencyColumn(TableColumn<RentalOrders, Double> column) {
        column.setCellFactory(tc -> new TableCell<RentalOrders, Double>() {
            @Override
            protected void updateItem(Double value, boolean empty) {
                super.updateItem(value, empty);
                if (empty || value == null) {
                    setText(null);
                } else {
                    setText(String.format("%.2f", value));
                }
            }
        });
    }

    private void loadRentalOrders() {
        List<RentalOrders> orders = loadRentalOrdersFromFile();
        rentalOrdersList.clear();
        rentalOrdersList.addAll(orders);
    }

    private List<RentalOrders> loadRentalOrdersFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("data/rentalOrders.dat"))) {
            return (List<RentalOrders>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("No rental orders file found. Starting with empty list.");
            return new ArrayList<>();
        } catch (Exception e) {
            System.err.println("Error loading rental orders: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @FXML
    public void btnNewRentalOrderClick(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(Objects.requireNonNull(
                getClass().getResource("/com/example/bethesdacarrental2/new-rental-order.fxml")));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void btnUpdateRentalOrderClick(ActionEvent event) throws IOException {
        RentalOrders selectedOrder = lvwRentalOrders.getSelectionModel().getSelectedItem();

        if (selectedOrder == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Сонголт хийгдээгүй");
            alert.setHeaderText(null);
            alert.setContentText("Засах захиалгаа сонгоно уу!");
            alert.showAndWait();
            return;
        }

        openUpdateOrderWithData(selectedOrder);
    }

    private void openUpdateOrderWithData(RentalOrders order) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/com/example/bethesdacarrental2/update-rental-order.fxml"));
            Parent root = loader.load();


            com.example.bethesdacarrental2.updaterentalorder.UpdateRentalOrderController controller =
                    loader.getController();

            controller.setReceiptNumber(order.getReceipt());

            Stage stage = (Stage) lvwRentalOrders.getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            showError("Захиалга нээхэд алдаа гарлаа!");
        }
    }

    @FXML
    public void btnCloseClick(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(Objects.requireNonNull(
                getClass().getResource("/com/example/bethesdacarrental2/main-view.fxml")));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void refreshTable() {
        loadRentalOrders();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Алдаа");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}