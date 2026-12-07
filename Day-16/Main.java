import java.io.*;
import java.util.*;
import java.util.stream.*;
import java.nio.file.*;

// TASK 3: Exception Hierarchy

class PaymentException extends Exception {
    PaymentException(String message) {
        super(message);
    }

    PaymentException(String message, Throwable cause) {
        super(message, cause);
    }
}

class ValidationException extends PaymentException {
    ValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}

class InvalidAmountException extends ValidationException {
    InvalidAmountException(String message, Throwable cause) {
        super(message, cause);
    }
}

class ReconciliationException extends PaymentException {
    ReconciliationException(String message) {
        super(message);
    }
}

// Payment class
class Payment {
    String id;
    String mode;
    double amount;

    Payment(String id, String mode, double amount) {
        this.id = id;
        this.mode = mode;
        this.amount = amount;
    }
}

// Audit writer
class AuditWriter implements AutoCloseable {

    BufferedWriter writer;

    AuditWriter(String file) throws IOException {
        writer = Files.newBufferedWriter(Paths.get(file));
    }

    void write(String message) throws IOException {
        writer.write(message);
        writer.newLine();
    }

    // TASK 2: AutoCloseable
    @Override
    public void close() throws IOException {
        System.out.println("Audit Writer closed");
        writer.close();
    }
}

// Store failed payment details
class Failure {
    String errorType;

    Failure(String errorType) {
        this.errorType = errorType;
    }
}

public class Main {

    // Validate payment amount
    static double validateAmount(String value)
            throws InvalidAmountException {

        double amount = Double.parseDouble(value);

        if (amount <= 0) {
            IllegalArgumentException cause =
                new IllegalArgumentException("Amount must be positive");

            throw new InvalidAmountException(
                "Invalid payment amount", cause);
        }

        return amount;
    }

    // TASK 1: Process payment row
    static Payment processRow(String line)
            throws PaymentException {

        String[] data = line.split(",", -1);

        if (data.length != 3) {
            throw new ValidationException(
                "Invalid CSV row format",
                new IllegalArgumentException("Expected 3 columns"));
        }

        String id = data[0];
        String mode = data[1];
        double amount = validateAmount(data[2]);

        if (mode.equalsIgnoreCase("UNKNOWN")) {
            throw new ReconciliationException(
                "Unknown payment mode");
        }

        return new Payment(id, mode, amount);
    }

    // TASK 4: Correct exception handling
    static void safeOperation() {
        try {
            int number = Integer.parseInt("ABC");
            System.out.println(number);

        } catch (NumberFormatException e) {
            System.out.println("Invalid number: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        String inputFile = "payments.csv";
        String auditFile = "audit.txt";
        String reportFile = "error_summary.txt";

        List<Payment> validPayments = new ArrayList<>();
        List<Failure> failures = new ArrayList<>();

        try {
            // Create 200 sample CSV records
            // if input file does not exist
            Path path = Paths.get(inputFile);

            if (!Files.exists(path)) {
                try (BufferedWriter bw =
                         Files.newBufferedWriter(path)) {

                    bw.write("ID,Mode,Amount");
                    bw.newLine();

                    for (int i = 1; i <= 200; i++) {

                        String amount = String.valueOf(i * 100);

                        if (i == 50) {
                            amount = "ABC";
                        }

                        if (i == 100) {
                            amount = "-500";
                        }

                        if (i == 150) {
                            amount = "";
                        }

                        String mode;

                        if (i % 3 == 0) {
                            mode = "UPI";
                        } else if (i % 3 == 1) {
                            mode = "CARD";
                        } else {
                            mode = "CASH";
                        }

                        bw.write("P" + i + "," + mode + "," + amount);
                        bw.newLine();
                    }
                }
            }

            // TASK 2: try-with-resources
            // Resources close in reverse declaration order.
            try (AuditWriter audit = new AuditWriter(auditFile);
                 BufferedReader br =
                     Files.newBufferedReader(path)) {

                String line;
                boolean header = true;

                while ((line = br.readLine()) != null) {

                    if (header) {
                        header = false;
                        continue;
                    }

                    try {
                        Payment payment = processRow(line);

                        validPayments.add(payment);

                        audit.write("SUCCESS: " + payment.id);

                    } catch (NumberFormatException e) {

                        // TASK 1: Handle unchecked exception
                        failures.add(new Failure(
                            "NumberFormatException"));

                        audit.write("FAILED: NumberFormatException");

                    } catch (InvalidAmountException e) {

                        // TASK 1: Custom checked exception
                        failures.add(new Failure(
                            "InvalidAmountException"));

                        audit.write("FAILED: InvalidAmountException");

                        System.out.println(
                            "Original cause: " + e.getCause());

                    } catch (ValidationException e) {

                        // TASK 3: Parent validation exception
                        failures.add(new Failure(
                            "ValidationException"));

                        audit.write("FAILED: ValidationException");

                    } catch (ReconciliationException e) {

                        // TASK 3: Reconciliation exception
                        failures.add(new Failure(
                            "ReconciliationException"));

                        audit.write("FAILED: ReconciliationException");

                    } catch (PaymentException e) {

                        // TASK 3: Parent exception
                        failures.add(new Failure(
                            "PaymentException"));

                        audit.write("FAILED: PaymentException");
                    }
                }

            } // TASK 2: BufferedReader closes first,
              // AuditWriter closes second.

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }

        System.out.println("\nTASK 1: PAYMENT FILE INGESTION");

        System.out.println("Valid Payments: " +
                           validPayments.size());

        System.out.println("Failed Payments: " +
                           failures.size());

        // TASK 4: Demonstrate specific exception handling
        System.out.println("\nTASK 4: SAFE EXCEPTION HANDLING");

        safeOperation();

        // TASK 5: Count failures by error type
        System.out.println("\nTASK 5: FAILURE SUMMARY");

        Map<String, Long> failureCount =
            failures.stream()
                .collect(Collectors.groupingBy(
                    f -> f.errorType,
                    Collectors.counting()
                ));

        failureCount.forEach((type, count) ->
            System.out.println(type + ": " + count)
        );

        // TASK 5: Total amount per payment mode
        System.out.println("\nTOTAL AMOUNT PER PAYMENT MODE");

        Map<String, Double> totalByMode =
            validPayments.stream()
                .collect(Collectors.groupingBy(
                    p -> p.mode,
                    Collectors.summingDouble(p -> p.amount)
                ));

        totalByMode.forEach((mode, total) ->
            System.out.println(mode + ": " + total)
        );

        // Create error summary report
        try (BufferedWriter report =
                 Files.newBufferedWriter(Paths.get(reportFile))) {

            report.write("PAYMENT ERROR SUMMARY");
            report.newLine();

            failureCount.forEach((type, count) -> {
                try {
                    report.write(type + ": " + count);
                    report.newLine();
                } catch (IOException e) {
                    throw new UncheckedIOException(e);
                }
            });

            report.write("\nTOTAL AMOUNT PER PAYMENT MODE");
            report.newLine();

            totalByMode.forEach((mode, total) -> {
                try {
                    report.write(mode + ": " + total);
                    report.newLine();
                } catch (IOException e) {
                    throw new UncheckedIOException(e);
                }
            });

            System.out.println("\nReport created: " + reportFile);

        } catch (IOException | UncheckedIOException e) {
            System.out.println("Report error: " + e.getMessage());
        }
    }
}

