public class Main {
    public static void main(String[] args) {

        // Create vehicle objects.
        Car car = new Car("TN01AB1234");
        Bike bike = new Bike("TN02CD5678");
        Van van = new Van("KA03EF9012");

        // Store different child objects in a Vehicle array.
        Vehicle[] vehicles = { car, bike, van };

        // Runtime polymorphism: the correct lateFee() runs for each object.
        System.out.println("------ LATE FEE DETAILS ------");
        for (Vehicle vehicle : vehicles) {
            System.out.printf("%s (%s): Rs. %.2f%n",
                    vehicle.getType(),
                    vehicle.getRegistrationNumber(),
                    vehicle.lateFee(2));
        }

        // Interface demonstration.
        System.out.println("\n------ INSURANCE DETAILS ------");
        Insurable[] insuredVehicles = { car, bike };
        for (Insurable item : insuredVehicles) {
            System.out.printf("Insurance amount: Rs. %.2f%n",
                    item.calculateInsurance());
        }

        // Composition: Rental HAS-A Vehicle and HAS-A Customer.
        Customer customer = new Customer(101, "Arun");
        Rental rental = new Rental(car, customer);

        // Billing is handled by a separate class.
        Billing billing = new Billing();
        billing.printBill(rental, 3, 1);

        // Printing vehicle details is handled by another class.
        RentalPrinter printer = new RentalPrinter();
        printer.printVehicleDetails(vehicles);
    }
}
