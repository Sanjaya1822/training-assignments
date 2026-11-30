public class RentalPrinter {

    public void printVehicleDetails(Vehicle[] vehicles) {
        System.out.println("------ AVAILABLE VEHICLES ------");

        for (Vehicle vehicle : vehicles) {
            System.out.println(
                vehicle.getType()
                + " | Registration: " + vehicle.getRegistrationNumber()
                + " | Daily rate: Rs. " + vehicle.getDailyRate()
            );
        }

        System.out.println("--------------------------------");
    }
}
