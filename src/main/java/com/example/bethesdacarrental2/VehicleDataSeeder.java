package com.example.bethesdacarrental2;

import com.example.bethesdacarrental2.models.Vehicle;
import com.example.bethesdacarrental2.models.enums.VehicleAvailabilities;
import com.example.bethesdacarrental2.models.enums.VehicleCategories;
import com.example.bethesdacarrental2.models.enums.VehicleCondition;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class VehicleDataSeeder {

    private static final String DEFAULT_IMAGE_PATH = "C:\\Users\\dell\\Downloads\\ford_fiesta.jpg";

    public static void seedVehicles() {
        List<Vehicle> vehicles = new ArrayList<>();

        vehicles.add(new Vehicle("2AM9952", "Ford", "Fiesta SE", 4, 5,
                VehicleCondition.DRIVEABLE, VehicleCategories.ECONOMY, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("6AD8274", "Mazda", "CX-9", 4, 5,
                VehicleCondition.EXCELLENT, VehicleCategories.MINI_VAN, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("8AG3584", "Toyota", "Sienna LE FWD", 4, 8,
                VehicleCondition.EXCELLENT, VehicleCategories.PASSENGER_VAN, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("KER204", "Ford", "Focus SF", 4, 5,
                VehicleCondition.EXCELLENT, VehicleCategories.COMPACT, VehicleAvailabilities.BEING_SERVICED, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("3AD9283", "Kia", "Rio EX", 4, 5,
                VehicleCondition.EXCELLENT, VehicleCategories.ECONOMY, VehicleAvailabilities.RENTED, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("8AE9294", "Lincoln", "MKT 3.5L", 4, 5,
                VehicleCondition.EXCELLENT, VehicleCategories.FULL_SIZE, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("KLT840", "Ford", "E-350 XL", 3, 15,
                VehicleCondition.DRIVEABLE, VehicleCategories.PASSENGER_VAN, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("8AL8033", "Toyota", "Corolla LE", 4, 5,
                VehicleCondition.EXCELLENT, VehicleCategories.COMPACT, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("4AF9284", "Toyota", "Tacoma", 2, 2,
                VehicleCondition.NEEDS_REPAIR, VehicleCategories.TRUCK, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("ADG279", "GMC", "Acadia SLE", 4, 5,
                VehicleCondition.EXCELLENT, VehicleCategories.SUV, VehicleAvailabilities.RENTED, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("1AD8049", "Dodge", "Charger SXT", 4, 5,
                VehicleCondition.EXCELLENT, VehicleCategories.STANDARD, VehicleAvailabilities.BEING_SERVICED, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("9MD3974", "Toyota", "Sienna LE FWD", 4, 8,
                VehicleCondition.DRIVEABLE, VehicleCategories.PASSENGER_VAN, VehicleAvailabilities.RENTED, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("5AJ9274", "BMW", "528i", 4, 5,
                VehicleCondition.EXCELLENT, VehicleCategories.FULL_SIZE, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("GTH295", "Kia", "Rio5", 4, 5,
                VehicleCondition.EXCELLENT, VehicleCategories.ECONOMY, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("8AT2408", "Mazda", "Miata MX-5", 2, 2,
                VehicleCondition.EXCELLENT, VehicleCategories.COMPACT, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("6AP2486", "Fiat", "500", 2, 4,
                VehicleCondition.EXCELLENT, VehicleCategories.ECONOMY, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("2AL9485", "Chrysler", "200", 2, 2,
                VehicleCondition.EXCELLENT, VehicleCategories.COMPACT, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("DFP924", "Toyota", "Sienna LE FWD", 4, 8,
                VehicleCondition.DRIVEABLE, VehicleCategories.PASSENGER_VAN, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("2MD8382", "Toyota", "RAV4 I4 4X4", 4, 5,
                VehicleCondition.EXCELLENT, VehicleCategories.SUV, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("8AR9374", "Honda", "Accord LX", 4, 5,
                VehicleCondition.EXCELLENT, VehicleCategories.STANDARD, VehicleAvailabilities.RENTED, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("5MD2084", "Chevrolet", "Equinox LS", 4, 5,
                VehicleCondition.DRIVEABLE, VehicleCategories.MINI_VAN, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("BND927", "Ford", "Fiesta SE", 4, 5,
                VehicleCondition.DRIVEABLE, VehicleCategories.ECONOMY, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("6AP2749", "Toyota", "Corolla LE", 4, 5,
                VehicleCondition.EXCELLENT, VehicleCategories.COMPACT, VehicleAvailabilities.RENTED, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("8AL7394", "Ford", "F-250 SD Reg Cab 4X4", 2, 2,
                VehicleCondition.EXCELLENT, VehicleCategories.TRUCK, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("4MD2840", "Chevrolet", "2500 LS", 3, 15,
                VehicleCondition.EXCELLENT, VehicleCategories.PASSENGER_VAN, VehicleAvailabilities.RENTED, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("G249580", "Nissan", "Sentra SR", 4, 5,
                VehicleCondition.EXCELLENT, VehicleCategories.COMPACT, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("3AK7397", "Chrysler", "200", 2, 2,
                VehicleCondition.EXCELLENT, VehicleCategories.COMPACT, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("VGT927", "Toyota", "Tundra Dbl Cab 4X4", 2, 5,
                VehicleCondition.EXCELLENT, VehicleCategories.TRUCK, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("2AT9274", "Ford", "Focus SF", 4, 5,
                VehicleCondition.EXCELLENT, VehicleCategories.COMPACT, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("6AH8429", "Lincoln", "MKT 3.5L", 4, 5,
                VehicleCondition.NEEDS_REPAIR, VehicleCategories.FULL_SIZE, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("8MD9284", "Ford", "Escape SE I4", 4, 5,
                VehicleCondition.EXCELLENT, VehicleCategories.MINI_VAN, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("PLD937", "Chevrolet", "Imapala LT", 4, 5,
                VehicleCondition.EXCELLENT, VehicleCategories.COMPACT, VehicleAvailabilities.BEING_SERVICED, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("5AK2974", "Fiat", "500", 2, 4,
                VehicleCondition.EXCELLENT, VehicleCategories.ECONOMY, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("1MD9284", "Ford", "Escape SE I4", 4, 5,
                VehicleCondition.EXCELLENT, VehicleCategories.MINI_VAN, VehicleAvailabilities.BEING_SERVICED, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("SDG624", "Chevrolet", "Volt", 4, 5,
                VehicleCondition.EXCELLENT, VehicleCategories.STANDARD, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("2AR9274", "Kia", "Rio SX", 4, 5,
                VehicleCondition.EXCELLENT, VehicleCategories.ECONOMY, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("JWJ814", "Cadillac", "CTS-V", 4, 5,
                VehicleCondition.EXCELLENT, VehicleCategories.FULL_SIZE, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("7MD9794", "Ford", "Focus SF", 4, 5,
                VehicleCondition.EXCELLENT, VehicleCategories.COMPACT, VehicleAvailabilities.RENTED, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("UQW118", "Chevrolet", "2500 LS", 3, 15,
                VehicleCondition.NEEDS_REPAIR, VehicleCategories.PASSENGER_VAN, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        vehicles.add(new Vehicle("2MD9247", "Toyota", "RAV4 I4 4X4", 4, 5,
                VehicleCondition.EXCELLENT, VehicleCategories.SUV, VehicleAvailabilities.AVAILABLE, DEFAULT_IMAGE_PATH));

        saveVehicles(vehicles);

        System.out.println("Successfully seeded " + vehicles.size() + " vehicles!");
    }

    private static void saveVehicles(List<Vehicle> vehicles) {
        File dir = new File("data");
        if (!dir.exists()) {
            dir.mkdirs();
        }

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("data/vehicles.dat"))) {
            oos.writeObject(vehicles);
            System.out.println("✓ Vehicles saved to data/vehicles.dat");
        } catch (IOException e) {
            System.err.println("✗ Error saving vehicles:");
            e.printStackTrace();
        }
    }

    public static List<Vehicle> loadVehicles() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("data/vehicles.dat"))) {
            return (List<Vehicle>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public static void main(String[] args) {
        System.out.println("Starting vehicle data seeding...\n");

        List<Vehicle> existingVehicles = loadVehicles();
        if (!existingVehicles.isEmpty()) {
            System.out.println("Warning: " + existingVehicles.size() + " vehicles already exist in the database.");
            System.out.println("Do you want to overwrite? (This will delete existing data)");
            System.out.println("Comment out this check if you want to proceed automatically.\n");
        }

        seedVehicles();

        List<Vehicle> savedVehicles = loadVehicles();
        System.out.println("Total vehicles in database: " + savedVehicles.size());
        System.out.println("\nSample vehicles:");
        for (int i = 0; i < Math.min(5, savedVehicles.size()); i++) {
            Vehicle v = savedVehicles.get(i);
            System.out.println("  - " + v.getTagNumber() + ": " + v.getMake() + " " + v.getModel()
                    + " (" + v.getCategory() + ")");
        }

        System.out.println("\n Data seeding complete!");
    }
}