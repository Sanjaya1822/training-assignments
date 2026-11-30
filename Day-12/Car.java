public class Car extends Vehicle implements Insurable {

    public Car(String registrationNumber) {
        super(registrationNumber, VehicleType.CAR);
    }

    @Override
    public double lateFee(int lateDays) {
        if (lateDays <= 0) {
            return 0;
        }
        return lateDays * 500.0;
    }

    @Override
    public double calculateInsurance() {
        return 1500.0;
    }
}
