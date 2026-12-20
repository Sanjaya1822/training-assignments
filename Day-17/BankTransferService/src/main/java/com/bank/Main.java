package com.bank;

import com.bank.concurrency.RaceConditionDemo;
import com.bank.concurrency.ThreadBenchmark;
import com.bank.dao.AccountDAO;
import com.bank.entity.Account;
import com.bank.exception.TransferException;
import com.bank.service.AccountCache;
import com.bank.service.TransferService;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    private static final TransferService transferService = new TransferService();
    private static final AccountDAO accountDAO = new AccountDAO();
    private static final AccountCache accountCache = new AccountCache(accountDAO);

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n===== BANK TRANSFER SERVICE =====");
                System.out.println("1. View account");
                System.out.println("2. Transfer using JDBC transaction");
                System.out.println("3. Transfer using stored procedure");
                System.out.println("4. Demonstrate race condition / synchronized / AtomicLong");
                System.out.println("5. Compare platform and virtual threads");
                System.out.println("6. Clear account cache");
                System.out.println("0. Exit");
                System.out.print("Choose: ");

                String choice = scanner.nextLine().trim();
                try {
                    switch (choice) {
                        case "1" -> viewAccount(scanner);
                        case "2" -> transfer(scanner, false);
                        case "3" -> transfer(scanner, true);
                        case "4" -> RaceConditionDemo.main(new String[0]);
                        case "5" -> ThreadBenchmark.main(new String[0]);
                        case "6" -> {
                            accountCache.clear();
                            System.out.println("Account cache cleared.");
                        }
                        case "0" -> {
                            System.out.println("Goodbye.");
                            return;
                        }
                        default -> System.out.println("Invalid choice.");
                    }
                } catch (TransferException | SQLException e) {
                    System.out.println("Operation failed: " + e.getMessage());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("Operation interrupted.");
                } catch (NumberFormatException e) {
                    System.out.println("Please enter valid numeric values.");
                }
            }
        }
    }

    private static void viewAccount(Scanner scanner) throws SQLException {
        System.out.print("Account ID: ");
        long id = Long.parseLong(scanner.nextLine().trim());
        Optional<Account> account = accountCache.findById(id);
        System.out.println(account.map(Account::toString).orElse("Account not found."));
    }

    private static void transfer(Scanner scanner, boolean useProcedure)
            throws TransferException {
        System.out.print("From account ID: ");
        long from = Long.parseLong(scanner.nextLine().trim());
        System.out.print("To account ID: ");
        long to = Long.parseLong(scanner.nextLine().trim());
        System.out.print("Amount: ");
        BigDecimal amount = new BigDecimal(scanner.nextLine().trim());

        if (useProcedure) {
            String status = transferService.transferUsingStoredProcedure(from, to, amount);
            System.out.println("Stored procedure result: " + status);
        } else {
            transferService.transfer(from, to, amount);
            System.out.println("Transfer successful. Transaction committed.");
        }

        // Cached balances may now be stale after a transfer.
        accountCache.clear();
    }
}
