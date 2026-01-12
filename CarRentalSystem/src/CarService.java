import java.util.*;
import java.io.PrintWriter;

public class CarService {

    private static final String CAR_FILE = "data/cars.txt";
    private static final String CUSTOMER_FILE = "data/customers.txt";
    private static final String RENTAL_FILE = "data/rentals.txt";

    public void addCar(String id, String brand) {
        Car car = new Car(id, brand, true);
        FileManager.writeToFile(CAR_FILE, car.toString());
        System.out.println("Car added successfully!");
    }

    public void addCustomer(String id, String name) {
        Customer customer = new Customer(id, name);
        FileManager.writeToFile(CUSTOMER_FILE, customer.toString());
        System.out.println("Customer added successfully!");
    }

    public void viewCars() {
        List<String> cars = FileManager.readFromFile(CAR_FILE);
        System.out.println("\nAvailable Cars:");
        for (String c : cars) {
            String[] data = c.split(",");
            if (Boolean.parseBoolean(data[2])) {
                System.out.println("Car ID: " + data[0] + " | Brand: " + data[1]);
            }
        }
    }

    public void rentCar(String carId, String customerId) {
        List<String> cars = FileManager.readFromFile(CAR_FILE);
        List<String> updated = new ArrayList<>();

        boolean found = false;

        for (String c : cars) {
            String[] data = c.split(",");
            if (data[0].equals(carId) && Boolean.parseBoolean(data[2])) {
                data[2] = "false";
                found = true;
            }
            updated.add(data[0] + "," + data[1] + "," + data[2]);
        }

        if (!found) {
            System.out.println("Car not available!");
            return;
        }

        FileManager.writeToFile(RENTAL_FILE, carId + "," + customerId);

        // Rewrite car file
        try {
            new PrintWriter(CAR_FILE).close();
            for (String line : updated)
                FileManager.writeToFile(CAR_FILE, line);
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Car rented successfully!");
    }
}
