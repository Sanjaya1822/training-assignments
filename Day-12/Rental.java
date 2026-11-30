public class Rental {
    private final Vehicle vehicle;
    private final Customer customer;

    public Rental(Vehicle vehicle, Customer customer) {
        if (vehicle == null || customer == null) {
            throw new IllegalArgumentException(
                "Vehicle and customer are required.");
        }
        this.vehicle = vehicle;
        this.customer = customer;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Customer getCustomer() {
        return customer;
    }

    // Rental amount without any late fee.
    public double calculateAmount(int rentalDays) {
        if (rentalDays <= 0) {
            throw new IllegalArgumentException(
                "Rental days must be greater than zero.");
        }
        return vehicle.getDailyRate() * rentalDays;
    }

    // Rental amount including the late fee.
    public double calculateAmount(int rentalDays, int lateDays) {
        if (lateDays < 0) {
            throw new IllegalArgumentException(
                "Late days cannot be negative.");
        }
        return calculateAmount(rentalDays) + vehicle.lateFee(lateDays);
    }
}
