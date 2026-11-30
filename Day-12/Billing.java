public class Billing {

    public void printBill(Rental rental, int rentalDays, int lateDays) {
        double rent = rental.calculateAmount(rentalDays);
        double lateFee = rental.getVehicle().lateFee(lateDays);
        double total = rent + lateFee;

        System.out.println("---------- RENTAL BILL ----------");
        System.out.println("Customer ID       : "
                + rental.getCustomer().getCustomerId());
        System.out.println("Customer Name     : "
                + rental.getCustomer().getName());
        System.out.println("Vehicle Type      : "
                + rental.getVehicle().getType());
        System.out.println("Registration No.  : "
                + rental.getVehicle().getRegistrationNumber());
        System.out.println("Rental Days       : " + rentalDays);
        System.out.printf("Daily Rate        : Rs. %.2f%n",
                rental.getVehicle().getDailyRate());
        System.out.printf("Rental Charge     : Rs. %.2f%n", rent);
        System.out.println("Late Days         : " + lateDays);
        System.out.printf("Late Fee          : Rs. %.2f%n", lateFee);
        System.out.printf("Total Amount      : Rs. %.2f%n", total);
        System.out.println("---------------------------------");
    }
}
