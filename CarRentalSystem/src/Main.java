import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CarService service = new CarService();

        while (true) {
            System.out.println("\n===== Car Rental System =====");
            System.out.println("1. Add Car");
            System.out.println("2. Add Customer");
            System.out.println("3. View Available Cars");
            System.out.println("4. Rent Car");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Car ID: ");
                    String carId = sc.nextLine();
                    System.out.print("Enter Brand: ");
                    String brand = sc.nextLine();
                    service.addCar(carId, brand);
                    break;

                case 2:
                    System.out.print("Enter Customer ID: ");
                    String cid = sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    service.addCustomer(cid, name);
                    break;

                case 3:
                    service.viewCars();
                    break;

                case 4:
                    System.out.print("Enter Car ID: ");
                    String rCar = sc.nextLine();
                    System.out.print("Enter Customer ID: ");
                    String rCus = sc.nextLine();
                    service.rentCar(rCar, rCus);
                    break;

                case 5:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
