import java.util.*;
// Common interface for Generic Repository
interface Identifiable {
    int getId();
}

// Product class
class Product implements Identifiable, Comparable<Product> {
    int id;
    String name;
    String category;
    int stock;

    Product(int id, String name, String category, int stock) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    // TASK 2: Comparable - Sort by category,
    // stock descending and name
    @Override
    public int compareTo(Product p) {
        int result = this.category.compareTo(p.category);

        if (result == 0) {
            result = Integer.compare(p.stock, this.stock);
        }

        if (result == 0) {
            result = this.name.compareTo(p.name);
        }

        return result;
    }

    public String toString() {
        return id + " " + name + " " + category + " " + stock;
    }
}

// Supplier class
class Supplier implements Identifiable {
    int id;
    String name;

    Supplier(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String toString() {
        return id + " " + name;
    }
}

// TASK 4: Generic Repository
class Repository<T extends Identifiable> {
    List<T> list = new ArrayList<>();

    void add(T obj) {
        list.add(obj);
    }

    void display() {
        for (T obj : list) {
            System.out.println(obj);
        }
    }
}

public class Main {

    public static void main(String[] args) {

        // TASK 1: HashMap Inventory Management

        HashMap<String, Product> inventory = new HashMap<>();

        Product p1 = new Product(1, "Laptop", "Electronics", 20);
        Product p2 = new Product(2, "Mouse", "Electronics", 5);
        Product p3 = new Product(3, "Chair", "Furniture", 15);

        // Add products
        inventory.put("P101", p1);
        inventory.put("P102", p2);
        inventory.put("P103", p3);

        System.out.println("TASK 1: INVENTORY");

        // Display inventory
        for (Product p : inventory.values()) {
            System.out.println(p);
        }

        // Update product
        p1.stock = 30;
        inventory.put("P101", p1);

        System.out.println("\nAfter Update:");
        System.out.println(inventory.get("P101"));

        // Remove product
        inventory.remove("P103");

        System.out.println("\nAfter Remove:");
        for (Product p : inventory.values()) {
            System.out.println(p);
        }

        // Low stock listing
        System.out.println("\nLow Stock Products:");

        for (Product p : inventory.values()) {
            if (p.stock < 10) {
                System.out.println(p);
            }
        }

        // TASK 2: Comparable and Comparator

        List<Product> products = new ArrayList<>();

        products.add(p1);
        products.add(p2);
        products.add(p3);

        System.out.println("\nTASK 2: COMPARABLE SORTING");

        Collections.sort(products);

        for (Product p : products) {
            System.out.println(p);
        }

        // Comparator: Sort by stock descending
        System.out.println("\nComparator Sorting:");

        products.sort(
            Comparator.comparingInt((Product p) -> p.stock).reversed()
        );

        for (Product p : products) {
            System.out.println(p);
        }

        // TASK 3: ArrayDeque Recent Activity Log

        ArrayDeque<String> activities = new ArrayDeque<>();

        System.out.println("\nTASK 3: RECENT ACTIVITY");

        for (int i = 1; i <= 12; i++) {

            if (activities.size() == 10) {
                activities.removeFirst();
            }

            activities.addLast("Stock Movement " + i);
        }

        System.out.println("Last 10 Activities:");

        for (String activity : activities) {
            System.out.println(activity);
        }

        // TASK 4: Generic Repository

        System.out.println("\nTASK 4: GENERIC REPOSITORY");

        Repository<Product> productRepo = new Repository<>();

        productRepo.add(p1);
        productRepo.add(p2);

        System.out.println("Products:");
        productRepo.display();

        Repository<Supplier> supplierRepo = new Repository<>();

        supplierRepo.add(new Supplier(101, "ABC Suppliers"));
        supplierRepo.add(new Supplier(102, "XYZ Suppliers"));

        System.out.println("Suppliers:");
        supplierRepo.display();

        // TASK 5: Autoboxing and Integer Cache

        System.out.println("\nTASK 5: AUTOBOXING");

        // Autoboxing
        int a = 10;
        Integer obj = a;

        // Unboxing
        Integer b = 20;
        int c = b;

        System.out.println("Autoboxing: " + obj);
        System.out.println("Unboxing: " + c);

        // Integer cache
        Integer x = 100;
        Integer y = 100;

        System.out.println("x == y: " + (x == y));

        // Outside default Integer cache range
        Integer m = 200;
        Integer n = 200;

        System.out.println("m == n: " + (m == n));

        // equals() compares values
        System.out.println("m.equals(n): " + m.equals(n));
    }
}
