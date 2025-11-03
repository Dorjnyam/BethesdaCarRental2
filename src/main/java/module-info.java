module com.example.bethesdacarrental {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.base;

    exports com.example.bethesdacarrental2;
    opens com.example.bethesdacarrental2 to javafx.fxml;

    exports com.example.bethesdacarrental2.rentalrates;
    opens com.example.bethesdacarrental2.rentalrates to javafx.fxml;

    exports com.example.bethesdacarrental2.bethesdacarrental;
    opens com.example.bethesdacarrental2.bethesdacarrental to javafx.graphics, javafx.fxml;

    exports com.example.bethesdacarrental2.employeeeditor;
    opens com.example.bethesdacarrental2.employeeeditor to javafx.graphics, javafx.fxml;

    exports com.example.bethesdacarrental2.employees;
    opens com.example.bethesdacarrental2.employees to javafx.graphics, javafx.fxml;

    exports com.example.bethesdacarrental2.vehicleeditor;
    opens com.example.bethesdacarrental2.vehicleeditor to javafx.graphics, javafx.fxml;

    exports com.example.bethesdacarrental2.vehicles;
    opens com.example.bethesdacarrental2.vehicles to javafx.graphics, javafx.fxml;

    exports com.example.bethesdacarrental2.newrentalorder;
    opens com.example.bethesdacarrental2.newrentalorder to javafx.graphics, javafx.fxml;

    exports com.example.bethesdacarrental2.updaterentalorder;
    opens com.example.bethesdacarrental2.updaterentalorder to javafx.graphics, javafx.fxml;

    exports com.example.bethesdacarrental2.rentalorders;
    opens com.example.bethesdacarrental2.rentalorders to javafx.graphics, javafx.fxml;
    exports com.example.bethesdacarrental2.models;
    opens com.example.bethesdacarrental2.models to javafx.fxml;
}
