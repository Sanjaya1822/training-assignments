import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.Period;
import java.time.DateTimeException;
import java.util.*;
import java.util.function.*;

// Invoice class
class Invoice {
    int id;
    LocalDate invoiceDate;
    LocalDate dueDate;
    double amount;

    Invoice(int id, LocalDate invoiceDate, double amount) {
        this.id = id;
        this.invoiceDate = invoiceDate;
        this.dueDate = invoiceDate.plusDays(30);
        this.amount = amount;
    }

    public String toString() {
        return "Invoice ID: " + id +
               ", Due Date: " + dueDate +
               ", Amount: " + amount;
    }
}

public class Main {

    public static void main(String[] args) {

        // TASK 1: LocalDate, Period and ChronoUnit

        System.out.println("TASK 1: DUE DATE CALCULATION");

        LocalDate invoiceDate = LocalDate.of(2026, 12, 1);

        // Calculate due date after 30 days
        LocalDate dueDate = invoiceDate.plusDays(30);

        System.out.println("Invoice Date: " + invoiceDate);
        System.out.println("Due Date: " + dueDate);

        // Using Period
        Period period = Period.between(invoiceDate, dueDate);

        System.out.println("Period: " + period);

        // Calculate overdue days
        LocalDate today = LocalDate.of(2027, 1, 5);

        long overdueDays = ChronoUnit.DAYS.between(dueDate, today);

        if (overdueDays > 0) {
            System.out.println("Overdue Days: " + overdueDays);
        } else {
            System.out.println("Invoice is not overdue");
        }


        // TASK 2: ZonedDateTime and Time Zones

        System.out.println("\nTASK 2: TIME ZONE CONVERSION");

        // Create timestamp in UTC
        Instant instant = Instant.parse("2026-12-01T10:00:00Z");

        // Convert to different time zones
        ZonedDateTime utc = instant.atZone(ZoneId.of("UTC"));

        ZonedDateTime india = instant.atZone(
            ZoneId.of("Asia/Kolkata"));

        ZonedDateTime newYork = instant.atZone(
            ZoneId.of("America/New_York"));

        System.out.println("UTC: " + utc);
        System.out.println("India: " + india);
        System.out.println("New York: " + newYork);

        // Instant vs LocalDateTime
        LocalDateTime local = LocalDateTime.now();

        System.out.println("Instant: " + instant);
        System.out.println("LocalDateTime: " + local);


        // TASK 3: Next Working Day

        System.out.println("\nTASK 3: NEXT WORKING DAY");

        LocalDate date = LocalDate.of(2026, 12, 25);

        List<LocalDate> holidays = Arrays.asList(
            LocalDate.of(2026, 12, 28),
            LocalDate.of(2026, 12, 29)
        );

        LocalDate nextDay = date.plusDays(1);

        while (
            nextDay.getDayOfWeek() == DayOfWeek.SATURDAY ||
            nextDay.getDayOfWeek() == DayOfWeek.SUNDAY ||
            holidays.contains(nextDay)
        ) {
            nextDay = nextDay.plusDays(1);
        }

        System.out.println("Given Date: " + date);
        System.out.println("Next Working Day: " + nextDay);


        // TASK 4: DateTimeFormatter and Exception Handling

        System.out.println("\nTASK 4: DATE FORMATTING");

        LocalDate currentDate = LocalDate.of(2026, 12, 7);

        // First pattern
        DateTimeFormatter format1 =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

        String formatted1 = currentDate.format(format1);

        System.out.println("Format 1: " + formatted1);

        // Second pattern
        DateTimeFormatter format2 =
            DateTimeFormatter.ofPattern("dd MMM yyyy");

        String formatted2 = currentDate.format(format2);

        System.out.println("Format 2: " + formatted2);

        // Parse date
        try {
            LocalDate parsedDate =
                LocalDate.parse("15-12-2026", format1);

            System.out.println("Parsed Date: " + parsedDate);

            // Invalid date example
            LocalDate invalidDate =
                LocalDate.parse("35-15-2026", format1);

            System.out.println(invalidDate);

        } catch (DateTimeException e) {
            System.out.println("Invalid date entered!");
        }


        // TASK 5: Supplier, Consumer, BiPredicate and Comparator

        System.out.println("\nTASK 5: FUNCTIONAL INTERFACES");

        // Supplier: Supplies a date
        Supplier<LocalDate> dateSupplier = () -> LocalDate.now();

        System.out.println("Today's Date: " + dateSupplier.get());

        // Consumer: Accepts and prints invoice
        Consumer<Invoice> invoiceConsumer =
            invoice -> System.out.println(invoice);

        Invoice i1 = new Invoice(
            101, LocalDate.of(2026, 10, 1), 5000);

        Invoice i2 = new Invoice(
            102, LocalDate.of(2026, 11, 1), 7000);

        Invoice i3 = new Invoice(
            103, LocalDate.of(2026, 12, 1), 3000);

        // Display invoices
        invoiceConsumer.accept(i1);
        invoiceConsumer.accept(i2);
        invoiceConsumer.accept(i3);

        // BiPredicate: Check whether invoice is overdue
        LocalDate checkDate = LocalDate.of(2027, 1, 5);

        BiPredicate<Invoice, LocalDate> isOverdue =
            (invoice, current) ->
                current.isAfter(invoice.dueDate);

        System.out.println("\nOverdue Status:");

        System.out.println("Invoice 101: " +
            isOverdue.test(i1, checkDate));

        System.out.println("Invoice 102: " +
            isOverdue.test(i2, checkDate));

        System.out.println("Invoice 103: " +
            isOverdue.test(i3, checkDate));

        // Comparator: Sort invoices by due date
        List<Invoice> invoices = new ArrayList<>();

        invoices.add(i1);
        invoices.add(i2);
        invoices.add(i3);

        invoices.sort(
            Comparator.comparing(invoice -> invoice.dueDate)
        );

        System.out.println("\nInvoices Sorted by Due Date:");

        for (Invoice invoice : invoices) {
            System.out.println(invoice);
        }
    }
}
