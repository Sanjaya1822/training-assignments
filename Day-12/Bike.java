public class Bike extends Vehicle implements Insurable {

    public Bike(String registrationNumber) {
        super(registrationNumber, VehicleType.BIKE);
    }

    @Override
    public double lateFee(int lateDays) {
        if (lateDays <= 0) {
            return 0;
        }
        return lateDays * 150.0;
    }

    @Override
    public double calculateInsurance() {
        return 500.0;
    }
}
