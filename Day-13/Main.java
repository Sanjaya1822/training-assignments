import java.util.*;
class InvoiceLine {
    String item;
    int quantity;
    double price;

    InvoiceLine(String item, int quantity, double price) {
        this.item = item;
        this.quantity = quantity;
        this.price = price;
    }

    // TASK 3: Override toString()
    @Override
    public String toString() {
        return item + " | " + quantity + " | " + price;
    }
}

class Invoice {

    // TASK 4: Static counter
    static int invoiceCounter;

    // TASK 4: Static initializer block
    static {
        invoiceCounter = 1000;
        System.out.println("Invoice system initialized");
    }

    // TASK 4: Final tax rate
    static final double TAX_RATE = 0.18;

    int invoiceNumber;
    List<InvoiceLine> items;

    Invoice(List<InvoiceLine> items) {
        this.invoiceNumber = ++invoiceCounter;
        this.items = items;
    }

    double calculateTotal() {
        double total = 0;

        for (InvoiceLine line : items) {
            total += line.quantity * line.price;
        }

        return total;
    }

    // TASK 3: Override toString()
    @Override
    public String toString() {
        return "Invoice Number: " + invoiceNumber +
               "\nTotal Amount: " + calculateTotal();
    }
}

class RetailInvoice extends Invoice {
    RetailInvoice(List<InvoiceLine> items) {
        super(items);
    }
}

class CorporateInvoice extends Invoice {
    CorporateInvoice(List<InvoiceLine> items) {
        super(items);
    }
}

public class Main {

    // TASK 1: String concatenation
    static String usingString(List<InvoiceLine> items) {
        String result = "";

        for (InvoiceLine line : items) {
            result += line.toString() + "\n";
        }

        return result;
    }

    // TASK 1: StringBuilder
    static String usingStringBuilder(List<InvoiceLine> items) {
        StringBuilder result = new StringBuilder();

        for (InvoiceLine line : items) {
            result.append(line.toString()).append("\n");
        }

        return result.toString();
    }

    // TASK 1: StringBuffer
    static String usingStringBuffer(List<InvoiceLine> items) {
        StringBuffer result = new StringBuffer();

        for (InvoiceLine line : items) {
            result.append(line.toString()).append("\n");
        }

        return result.toString();
    }

    public static void main(String[] args) {

        List<InvoiceLine> items = new ArrayList<>();

        for (int i = 1; i <= 1000; i++) {
            items.add(new InvoiceLine("Product" + i, 2, 100));
        }

        // TASK 1: Compare execution time
        long start, end;

        start = System.nanoTime();
        usingString(items);
        end = System.nanoTime();
        System.out.println("String time: " + (end - start));

        start = System.nanoTime();
        usingStringBuilder(items);
        end = System.nanoTime();
        System.out.println("StringBuilder time: " + (end - start));

        start = System.nanoTime();
        usingStringBuffer(items);
        end = System.nanoTime();
        System.out.println("StringBuffer time: " + (end - start));

        // TASK 2: String.format() and aligned columns
        String formatted = String.format(
            "%-15s %10s %10s",
            "Product", "Quantity", "Price"
        );

        System.out.println("\n" + formatted);

        // TASK 2: Text block template
        String invoiceTemplate = """
                -------------------------
                     CUSTOMER INVOICE
                -------------------------
                Product : Laptop
                Quantity: 2
                Price   : Rs. 50000
                -------------------------
                """;

        System.out.println(invoiceTemplate);

        // TASK 3: Create and print Invoice object
        Invoice invoice = new Invoice(items);
        System.out.println(invoice);

        // TASK 3: Print InvoiceLine object
        System.out.println(items.get(0));

        // TASK 4: Static and final
        System.out.println("Tax Rate: " + Invoice.TAX_RATE);
        System.out.println("Invoice Counter: " +
                           Invoice.invoiceCounter);

        // TASK 5: instanceof pattern matching
        Invoice retail = new RetailInvoice(items);
        Invoice corporate = new CorporateInvoice(items);

        if (retail instanceof RetailInvoice r) {
            System.out.println("Retail Invoice: " + r.invoiceNumber);
        }

        if (corporate instanceof CorporateInvoice c) {
            System.out.println("Corporate Invoice: " + c.invoiceNumber);
        }
    }
}
