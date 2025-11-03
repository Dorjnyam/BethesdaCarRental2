package com.example.bethesdacarrental2.updaterentalorder;

import com.example.bethesdacarrental2.models.Employee;
import com.example.bethesdacarrental2.models.RentalOrders;
import com.example.bethesdacarrental2.models.RentalRates;
import com.example.bethesdacarrental2.models.Vehicle;
import com.example.bethesdacarrental2.models.enums.*;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Side;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import javafx.util.converter.NumberStringConverter;

import java.io.*;
import java.net.URL;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

import static java.time.temporal.ChronoUnit.DAYS;

public class UpdateRentalOrderController implements Initializable {
    @FXML
    private Button btnCalculate;
    @FXML
    private Button btnClose;
    @FXML
    private Button btnOpen;
    @FXML
    private Button btnPrint;
    @FXML
    private Button btnPrintPreview;
    @FXML
    private Button btnRentalRates;
    @FXML
    private Button btnUpdateRentalOrder;
    @FXML
    private ComboBox<NewRentalOrderState> cbxCustomerStates;
    @FXML
    private ComboBox<NewRentalOrderStatus> cbxOrderStatus;
    @FXML
    private ComboBox<NewRentalOrderTankLevel> cbxTanksLevels;
    @FXML
    private ComboBox<NewRentalOrderCondition> cbxVehicleConditions;
    @FXML
    private DatePicker dtpDateProcessed;
    @FXML
    private DatePicker dtpRentEndDate;
    @FXML
    private DatePicker dtpRentStartDate;
    @FXML
    private TextField txtCustomerAddress;
    @FXML
    private TextField txtCustomerCity;
    @FXML
    private TextField txtCustomerFirstName;
    @FXML
    private TextField txtCustomerLastName;
    @FXML
    private TextField txtCustomerZIPCode;
    @FXML
    private TextField txtEmployeeName;
    @FXML
    private TextField txtEmployeeNumber;
    @FXML
    private TextField txtMake;
    @FXML
    private TextField txtMileageEnd;
    @FXML
    private TextField txtMileageStart;
    @FXML
    private TextField txtMileageTotal;
    @FXML
    private TextField txtModel;
    @FXML
    private TextArea txtNotes;
    @FXML
    private TextField txtOrderTotal;
    @FXML
    private TextField txtRateApplied;
    @FXML
    private TextField txtReceiptNumber;
    @FXML
    private TextField txtSubTotal;
    @FXML
    private TextField txtTagNumber;
    @FXML
    private TextField txtTaxAmount;
    @FXML
    private TextField txtTaxRate;
    @FXML
    private TextField txtTotalDays;

    private ContextMenu employeeSuggestions = new ContextMenu();
    private ContextMenu vehicleSuggestions = new ContextMenu();
    private List<Employee> employees = new ArrayList<>();
    private List<Vehicle> vehicles = new ArrayList<>();
    private List<RentalRates> rentalRatesList = new ArrayList<>();
    private RentalOrders currentOrder;

    private final ObjectProperty<LocalDate> startDate = new SimpleObjectProperty<>(LocalDate.now());
    private final ObjectProperty<LocalDate> endDate = new SimpleObjectProperty<>(LocalDate.now());
    private final IntegerProperty days = new SimpleIntegerProperty(1);

    @FXML
    public void btnCloseClick(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/example/bethesdacarrental2/rental-orders.fxml")));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    void btnRentalRatesClick(ActionEvent event) throws IOException {
        new com.example.bethesdacarrental2.rentalrates.RentalRatesApplication().start(new Stage());
    }

    @FXML
    void btnCalculateClick(ActionEvent event) {
        calculateTotals();
    }

    private void calculateTotals() {
        try {
            int totalDays = days.get();
            double rateApplied = txtRateApplied.getText().isEmpty() ? 0.0 : Double.parseDouble(txtRateApplied.getText());
            double taxRate = txtTaxRate.getText().isEmpty() ? 0.0 : Double.parseDouble(txtTaxRate.getText());

            double subTotal = totalDays * rateApplied;
            double taxAmount = subTotal * taxRate / 100;
            double orderTotal = subTotal + taxAmount;

            txtSubTotal.setText(String.format("%.2f", subTotal));
            txtTaxAmount.setText(String.format("%.2f", taxAmount));
            txtOrderTotal.setText(String.format("%.2f", orderTotal));
        } catch (NumberFormatException e) {
            showError("Тооны утга буруу байна. Дахин оролдоно уу!");
        }
    }

    @FXML
    public void btnOpenClick(ActionEvent event) {
        if (txtReceiptNumber.getText().isEmpty()) {
            showError("Нэхэмжлэлийн дугаар оруулна уу!");
            return;
        }

        try {
            int receiptNumber = Integer.parseInt(txtReceiptNumber.getText());
            loadOrderByReceipt(receiptNumber);
        } catch (NumberFormatException e) {
            showError("Нэхэмжлэлийн дугаар зөв оруулна уу!");
        }
    }

    private void loadOrderByReceipt(int receiptNumber) {
        List<RentalOrders> orders = loadRentalOrders();

        currentOrder = orders.stream()
                .filter(o -> o.getReceipt() == receiptNumber)
                .findFirst()
                .orElse(null);

        if (currentOrder == null) {
            showError("Нэхэмжлэл олдсонгүй!");
            return;
        }

        loadOrderToForm(currentOrder);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Амжилттай");
        alert.setHeaderText(null);
        alert.setContentText("Захиалга амжилттай дуудагдлаа.");
        alert.showAndWait();
    }

    public void setReceiptNumber(int receiptNumber) {
        txtReceiptNumber.setText(String.valueOf(receiptNumber));
        loadOrderByReceipt(receiptNumber);
    }

    private void loadOrderToForm(RentalOrders order) {
        txtCustomerFirstName.setText(order.getFirstName());
        txtCustomerLastName.setText(order.getLastName());
        txtCustomerAddress.setText(order.getAddress());
        txtCustomerCity.setText(order.getAddress());
        cbxCustomerStates.setValue(order.getState());
        txtCustomerZIPCode.setText(order.getZipCode());

        if (order.getEmployee() != null) {
            txtEmployeeNumber.setText(order.getEmployee().getEmployeeNumber());
            txtEmployeeName.setText(order.getEmployee().getFirstName() + " " + order.getEmployee().getLastName());
        }

        if (order.getVehicle() != null) {
            txtTagNumber.setText(order.getVehicle().getTagNumber());
            txtMake.setText(order.getVehicle().getMake());
            txtModel.setText(order.getVehicle().getModel());
//            cbxVehicleConditions.setValue(order.getVehicle().getCondition());
        }

        dtpDateProcessed.setValue(order.getDateProcessed());
        dtpRentStartDate.setValue(order.getRentDateStart());
        dtpRentEndDate.setValue(order.getRentDateEnd());
        days.set(order.getTotalDate());

        txtMileageStart.setText(String.format("%.2f", order.getMileageStart()));
        txtMileageEnd.setText(String.format("%.2f", order.getMileageEnd()));
        txtMileageTotal.setText(String.format("%.2f", order.getMileageTotal()));

        cbxTanksLevels.setValue(order.getTank());

        if (order.getRateApplied() != null) {
            txtRateApplied.setText(String.format("%.2f", order.getRateApplied().getDaily()));
        }
        txtSubTotal.setText(String.format("%.2f", order.getSubTotal()));
        txtTaxRate.setText(String.format("%.2f", order.getTaxRate()));
        txtTaxAmount.setText(String.format("%.2f", order.getTaxAmount()));
        txtOrderTotal.setText(String.format("%.2f", order.getOrderTotal()));

        cbxOrderStatus.setValue(order.getOrderStatus());
        txtNotes.setText(order.getNotes());
    }

    @FXML
    public void btnUpdateRentalOrderClick(ActionEvent event) {
        if (currentOrder == null) {
            showError("Эхлээд захиалга дуудна уу!");
            return;
        }

        try {
            if (txtEmployeeNumber.getText().isEmpty()) {
                showError("Ажилтны дугаар оруулна уу!");
                return;
            }

            if (txtTagNumber.getText().isEmpty()) {
                showError("Машины дугаар оруулна уу!");
                return;
            }

            if (txtCustomerFirstName.getText().isEmpty() || txtCustomerLastName.getText().isEmpty()) {
                showError("Захиалагчийн нэр оруулна уу!");
                return;
            }

            if (txtMileageStart.getText().isEmpty() || txtMileageEnd.getText().isEmpty()) {
                showError("Гүйлтийн мэдээлэл оруулна уу!");
                return;
            }


            currentOrder.setFirstName(txtCustomerFirstName.getText());
            currentOrder.setLastName(txtCustomerLastName.getText());
            currentOrder.setAddress(txtCustomerAddress.getText());
            currentOrder.setState(cbxCustomerStates.getValue());
            currentOrder.setZipCode(txtCustomerZIPCode.getText());


            Employee selectedEmployee = employees.stream()
                    .filter(emp -> emp.getEmployeeNumber().equals(txtEmployeeNumber.getText()))
                    .findFirst()
                    .orElse(null);

            if (selectedEmployee != null) {
                currentOrder.setEmployee(selectedEmployee);
            }


            Vehicle selectedVehicle = vehicles.stream()
                    .filter(v -> v.getTagNumber().equals(txtTagNumber.getText()))
                    .findFirst()
                    .orElse(null);

            if (selectedVehicle != null) {
                currentOrder.setVehicle(selectedVehicle);
            }


            currentOrder.setDateProcessed(dtpDateProcessed.getValue());
            currentOrder.setRentDateStart(dtpRentStartDate.getValue());
            currentOrder.setRentDateEnd(dtpRentEndDate.getValue());
            currentOrder.setTotalDate(days.get());


            double start = Double.parseDouble(txtMileageStart.getText());
            double end = Double.parseDouble(txtMileageEnd.getText());
            currentOrder.setMileageStart(start);
            currentOrder.setMileageEnd(end);
            currentOrder.setMileageTotal(end - start);


            currentOrder.setTank(cbxTanksLevels.getValue());


            if (selectedVehicle != null) {
                RentalRates appliedRate = rentalRatesList.stream()
                        .filter(r -> r.getCategory().equalsIgnoreCase(selectedVehicle.getCategory().name()))
                        .findFirst()
                        .orElse(null);

                if (appliedRate != null) {
                    currentOrder.setRateApplied(appliedRate);
                }
            }


            currentOrder.setSubTotal(Double.valueOf(txtSubTotal.getText()));
            currentOrder.setTaxRate(Double.valueOf(txtTaxRate.getText()));
            currentOrder.setTaxAmount(Double.valueOf(txtTaxAmount.getText()));
            currentOrder.setOrderTotal(Double.valueOf(txtOrderTotal.getText()));


            currentOrder.setOrderStatus(cbxOrderStatus.getValue());
            currentOrder.setNotes(txtNotes.getText());


            List<RentalOrders> allOrders = loadRentalOrders();
            for (int i = 0; i < allOrders.size(); i++) {
                if (allOrders.get(i).getReceipt() == currentOrder.getReceipt()) {
                    allOrders.set(i, currentOrder);
                    break;
                }
            }
            saveRentalOrders(allOrders);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Амжилттай");
            alert.setHeaderText(null);
            alert.setContentText("Захиалга амжилттай шинэчлэгдлээ. Нэхэмжлэлийн №: " + currentOrder.getReceipt());
            alert.showAndWait();

            clearForm();
            currentOrder = null;

        } catch (Exception e) {
            showError("Алдаа гарлаа. Бүх талбаруудыг зөв бөглөнө үү!");
            e.printStackTrace();
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        cbxTanksLevels.getItems().setAll(NewRentalOrderTankLevel.values());
        cbxTanksLevels.getSelectionModel().selectFirst();

        cbxCustomerStates.getItems().setAll(NewRentalOrderState.values());
        cbxCustomerStates.getSelectionModel().selectFirst();

        cbxOrderStatus.getItems().setAll(NewRentalOrderStatus.values());
        cbxOrderStatus.getSelectionModel().selectFirst();

        cbxVehicleConditions.getItems().setAll(NewRentalOrderCondition.values());
        cbxVehicleConditions.getSelectionModel().selectFirst();


        dtpDateProcessed.setValue(LocalDate.now());
        txtTaxRate.setText("7.75");
        txtMileageStart.setText("0.00");
        txtMileageEnd.setText("0.00");
        txtMileageTotal.setText("0.00");
        txtRateApplied.setText("0.00");
        txtSubTotal.setText("0.00");
        txtTaxAmount.setText("0.00");
        txtOrderTotal.setText("0.00");


        dtpRentStartDate.valueProperty().bindBidirectional(startDate);
        dtpRentEndDate.valueProperty().bindBidirectional(endDate);


        startDate.addListener((obs, oldVal, newVal) -> updateDays());
        endDate.addListener((obs, oldVal, newVal) -> updateDays());


        txtTotalDays.textProperty().bindBidirectional(days, new NumberStringConverter());


        days.addListener((obs, oldVal, newVal) -> {
            if (startDate.get() != null && newVal != null && newVal.intValue() > 0) {
                try {
                    endDate.set(startDate.get().plusDays(newVal.intValue() - 1));
                    calculateTotals();
                } catch (Exception e) {
                    showError("Өдрийг тооцоолох үед алдаа гарлаа.");
                }
            }
        });


        employees = loadEmployees();
        vehicles = loadVehicles();
        rentalRatesList = loadRentalRates();


        setupEmployeeAutocomplete();
        setupVehicleAutocomplete();


        setupMileageCalculation();


        txtRateApplied.textProperty().addListener((obs, oldVal, newVal) -> calculateTotals());
        txtTaxRate.textProperty().addListener((obs, oldVal, newVal) -> calculateTotals());
    }

    private void setupMileageCalculation() {
        txtMileageStart.textProperty().addListener((obs, oldVal, newVal) -> calculateMileage());
        txtMileageEnd.textProperty().addListener((obs, oldVal, newVal) -> calculateMileage());
    }

    private void calculateMileage() {
        try {
            if (txtMileageStart.getText().isEmpty() || txtMileageEnd.getText().isEmpty()) {
                return;
            }

            double start = Double.parseDouble(txtMileageStart.getText());
            double end = Double.parseDouble(txtMileageEnd.getText());
            double total = end - start;

            if (total < 0) {
                showError("Эцсийн км эхний км-ээс бага байж болохгүй!");
                txtMileageTotal.setText("0.00");
            } else {
                txtMileageTotal.setText(String.format("%.2f", total));
            }
        } catch (NumberFormatException e) {
            txtMileageTotal.setText("0.00");
        }
    }

    private void clearForm() {
        txtReceiptNumber.clear();
        txtCustomerFirstName.clear();
        txtCustomerLastName.clear();
        txtCustomerAddress.clear();
        txtCustomerCity.clear();
        txtCustomerZIPCode.clear();
        txtEmployeeNumber.clear();
        txtEmployeeName.clear();
        txtTagNumber.clear();
        txtMake.clear();
        txtModel.clear();
        txtMileageStart.setText("0.00");
        txtMileageEnd.setText("0.00");
        txtMileageTotal.setText("0.00");
        txtRateApplied.setText("0.00");
        txtSubTotal.setText("0.00");
        txtTaxAmount.setText("0.00");
        txtOrderTotal.setText("0.00");
        txtTaxRate.setText("7.75");
        txtNotes.clear();
        dtpDateProcessed.setValue(LocalDate.now());
        dtpRentStartDate.setValue(LocalDate.now());
        dtpRentEndDate.setValue(LocalDate.now());
        days.set(1);
        cbxTanksLevels.getSelectionModel().selectFirst();
        cbxOrderStatus.getSelectionModel().selectFirst();
        cbxVehicleConditions.getSelectionModel().selectFirst();
    }

    private List<RentalRates> loadRentalRates() {
        List<RentalRates> rates = new ArrayList<>();
        rates.add(new RentalRates("ECONOMY", 35.95, 32.75, 28.95, 24.95));
        rates.add(new RentalRates("COMPACT", 39.95, 35.75, 32.95, 28.95));
        rates.add(new RentalRates("STANDARD", 45.95, 39.75, 35.95, 32.95));
        rates.add(new RentalRates("FULL_SIZE", 49.95, 42.75, 38.95, 35.95));
        rates.add(new RentalRates("MINI_VAN", 55.95, 50.75, 45.95, 42.95));
        rates.add(new RentalRates("SUV", 55.95, 50.75, 45.95, 42.95));
        rates.add(new RentalRates("TRUCK", 42.75, 38.75, 35.95, 32.95));
        rates.add(new RentalRates("VAN", 69.95, 62.75, 55.95, 52.95));
        return rates;
    }

    public List<RentalOrders> loadRentalOrders() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("data/rentalOrders.dat"))) {
            return (List<RentalOrders>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public void saveRentalOrders(List<RentalOrders> rentalOrders) {
        File dir = new File("data");
        if (!dir.exists()) dir.mkdirs();
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("data/rentalOrders.dat"))) {
            oos.writeObject(rentalOrders);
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

    private List<Vehicle> loadVehicles() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("data/vehicles.dat"))) {
            return (List<Vehicle>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    private void setupEmployeeAutocomplete() {
        txtEmployeeName.textProperty().addListener((obs, oldText, newText) -> showEmployeeSuggestions(newText));
        txtEmployeeNumber.textProperty().addListener((obs, oldText, newText) -> showEmployeeSuggestions(newText));

        txtEmployeeName.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal) employeeSuggestions.hide();
        });
        txtEmployeeNumber.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal) employeeSuggestions.hide();
        });
    }

    private void showEmployeeSuggestions(String newText) {
        employeeSuggestions.getItems().clear();
        if (newText.isEmpty()) {
            employeeSuggestions.hide();
            return;
        }

        List<Employee> filtered = employees.stream()
                .filter(emp -> emp.getEmployeeNumber().toLowerCase().contains(newText.toLowerCase())
                        || emp.getFirstName().toLowerCase().contains(newText.toLowerCase())
                        || emp.getLastName().toLowerCase().contains(newText.toLowerCase()))
                .collect(Collectors.toList());

        if (filtered.isEmpty()) {
            employeeSuggestions.hide();
            return;
        }

        for (Employee emp : filtered) {
            MenuItem item = new MenuItem(emp.getFirstName() + " " + emp.getLastName() + " (ID: " + emp.getEmployeeNumber() + ")");
            item.setOnAction(e -> {
                txtEmployeeName.setText(emp.getFirstName() + " " + emp.getLastName());
                txtEmployeeNumber.setText(emp.getEmployeeNumber());
                employeeSuggestions.hide();
            });
            employeeSuggestions.getItems().add(item);
        }

        TextField focusedField = txtEmployeeName.isFocused() ? txtEmployeeName : txtEmployeeNumber;
        employeeSuggestions.show(focusedField, Side.BOTTOM, 0, 0);
    }

    private void setupVehicleAutocomplete() {
        txtMake.textProperty().addListener((obs, oldText, newText) -> showVehicleSuggestions(newText));
        txtModel.textProperty().addListener((obs, oldText, newText) -> showVehicleSuggestions(newText));
        txtTagNumber.textProperty().addListener((obs, oldText, newText) -> showVehicleSuggestions(newText));

        txtMake.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal) vehicleSuggestions.hide();
        });
        txtModel.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal) vehicleSuggestions.hide();
        });
        txtTagNumber.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal) vehicleSuggestions.hide();
        });
    }

    private void showVehicleSuggestions(String newText) {
        vehicleSuggestions.getItems().clear();
        if (newText.isEmpty()) {
            vehicleSuggestions.hide();
            return;
        }

        List<Vehicle> filtered = vehicles.stream()
                .filter(v -> v.getMake().toLowerCase().contains(newText.toLowerCase())
                        || v.getModel().toLowerCase().contains(newText.toLowerCase())
                        || v.getTagNumber().toLowerCase().contains(newText.toLowerCase()))
                .collect(Collectors.toList());

        if (filtered.isEmpty()) {
            vehicleSuggestions.hide();
            return;
        }

        for (Vehicle v : filtered) {
            MenuItem item = new MenuItem(v.getTagNumber() + " - " + v.getMake() + " " + v.getModel() + " (" + v.getCategory() + ")");
            item.setOnAction(e -> {
                txtTagNumber.setText(v.getTagNumber());
                txtMake.setText(v.getMake());
                txtModel.setText(v.getModel());
                cbxVehicleConditions.getSelectionModel().select(v.getCondition().ordinal());
                vehicleSuggestions.hide();


                RentalRates match = rentalRatesList.stream()
                        .filter(r -> r.getCategory().equalsIgnoreCase(v.getCategory().name()))
                        .findFirst()
                        .orElse(null);

                if (match != null) {
                    txtRateApplied.setText(String.format("%.2f", match.getDaily()));
                } else {
                    txtRateApplied.setText("0.00");
                }


                calculateTotals();
            });
            vehicleSuggestions.getItems().add(item);
        }

        TextField focusedField = txtTagNumber.isFocused() ? txtTagNumber :
                (txtMake.isFocused() ? txtMake : txtModel);
        vehicleSuggestions.show(focusedField, Side.BOTTOM, 0, 0);
    }

    public void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Анхааруулга");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    void updateDays() {
        if (startDate.get() == null || endDate.get() == null) return;

        long computed = DAYS.between(startDate.get(), endDate.get()) + 1;

        if (computed <= 0) {
            showError("Эхлэх өдрөөс өмнөх өдөр байж болохгүй");
            endDate.set(startDate.get());
            days.set(1);
        } else {
            days.set((int) computed);
        }
    }

    @FXML
    void keyTotalDays(KeyEvent event) {
        switch (event.getCode()) {
            case UP -> {
                days.set(days.get() + 1);
                calculateTotals();
            }
            case DOWN -> {
                if (days.get() > 1) {
                    days.set(days.get() - 1);
                    calculateTotals();
                }
            }
        }
    }
}