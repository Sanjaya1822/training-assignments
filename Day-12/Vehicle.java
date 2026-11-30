public abstract class Vehicle {
    private final String registrationNumber;
    private final VehicleType type;

    public Vehicle(String registrationNumber, VehicleType type) {
        if (registrationNumber == null ||
            !registrationNumber.toUpperCase().matches(
                "[A-Z]{2}[0-9]{2}[A-Z]{1,2}[0-9]{4}")) {
            throw new IllegalArgumentException(
                "Invalid registration number. Example: TN01AB1234");
        }

        if (type == null) {
            throw new IllegalArgumentException("Vehicle type cannot be null.");
        }

        this.registrationNumber = registrationNumber.toUpperCase();
        this.type = type;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public VehicleType getType() {
        return type;
    }

    public double getDailyRate() {
        return type.getDailyRate();
    }

    // Each vehicle provides its own late-fee calculation.
    public abstract double lateFee(int lateDays);
}
