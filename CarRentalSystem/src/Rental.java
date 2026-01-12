public class Rental {
    private String carId;
    private String customerId;

    public Rental(String carId, String customerId) {
        this.carId = carId;
        this.customerId = customerId;
    }

    @Override
    public String toString() {
        return carId + "," + customerId;
    }
}
