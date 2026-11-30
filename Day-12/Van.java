public class Van extends Vehicle {

    public Van(String registrationNumber) {
        super(registrationNumber, VehicleType.VAN);
    }

    @Override
    public double lateFee(int lateDays) {
        if (lateDays <= 0) {
            return 0;
        }
        return lateDays * 800.0;
    }
}
