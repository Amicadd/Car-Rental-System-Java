public class Car {
    private String carId;
    private String brand;
    private boolean isAvailable;

    public Car(String carId, String brand, boolean isAvailable) {
        this.carId = carId;
        this.brand = brand;
        this.isAvailable = isAvailable;
    }

    public String getCarId() {
        return carId;
    }

    public String getBrand() {
        return brand;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean status) {
        this.isAvailable = status;
    }

    @Override
    public String toString() {
        return carId + "," + brand + "," + isAvailable;
    }
}
