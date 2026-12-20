# Bank Transfer Service – Hexaware Day 17, Set 2

Java 21 + Maven + MySQL implementation of **Bank Transfer Service with Concurrency**.

## Assignment coverage

1. **Race condition:** `RaceConditionDemo` runs concurrent increments against an unsafe `long`, a `synchronized` method, and `AtomicLong`.
2. **Platform vs virtual threads:** `ThreadBenchmark` runs 10,000 simulated I/O tasks using a fixed pool of 200 platform threads and a virtual-thread-per-task executor. It prints elapsed time and an approximate heap-change observation.
3. **JDBC transaction:** `TransferService.transfer()` disables auto-commit, debits, credits, commits on success, and rolls back on failure.
4. **Stored procedure:** `transferUsingStoredProcedure()` calls `transfer_funds` with `CallableStatement`, IN parameters and an OUT status; SQL failures are translated to `TransferException`.
5. **Concurrent cache:** `AccountCache` uses `ConcurrentHashMap` for account lookups.

## Requirements

- JDK 21 (virtual threads require Java 21 or later)
- Maven 3.8+
- MySQL 8.0+

## Setup

1. Open MySQL Workbench or a MySQL terminal.
2. Run `database/bank_transfer.sql`. This creates `BankTransferDB`, the `accounts` table, sample accounts and the `transfer_funds` procedure.
3. Open `src/main/resources/db.properties`.
4. Set your MySQL username and password. Do not commit real credentials to a public repository.
5. From the project root, run:

```bash
mvn clean compile
```

## Run the application

```bash
mvn exec:java
```

The menu lets you view accounts, run a normal JDBC transfer, call the stored procedure, run the concurrency demonstration, and benchmark platform vs virtual threads.

## Run demonstrations directly

```bash
mvn exec:java -Dexec.mainClass="com.bank.concurrency.RaceConditionDemo"
mvn exec:java -Dexec.mainClass="com.bank.concurrency.ThreadBenchmark"
```

## Suggested evidence to capture

- **Race condition:** console output showing expected, unsafe, synchronized and atomic balances. The unsafe result is nondeterministic and can occasionally equal the expected result.
- **Thread comparison:** console output with elapsed time and approximate heap-change values for both executors. Results depend on machine, JDK, load and JVM settings; do not treat one run as a universal benchmark.
- **Successful transaction:** transfer a small amount between accounts 1001 and 1002, then view both balances.
- **Rollback:** try transferring more than the source account's available balance (for example, 999999 from account 1001). Confirm the rollback message and verify the balances remain unchanged.
- **Stored procedure:** use menu option 3 for a successful transfer, then repeat with insufficient funds to demonstrate rollback.

## Important design notes

- Each transfer obtains its own JDBC connection. A JDBC `Connection` is not intended to be shared concurrently among independent tasks.
- The account cache uses `ConcurrentHashMap`, which supports concurrent access. A plain `HashMap` does not provide thread-safe concurrent updates.
- The cache is cleared after a transfer so later reads do not keep the old balance.
- A connection pool (for example, HikariCP) would reuse managed connections rather than opening a new physical database connection for every operation. This assignment uses `DriverManager` to keep the JDBC flow visible and simple.
- Heap change is only a rough observation, not a precise measurement of total thread memory. For a rigorous benchmark, use JFR or a dedicated benchmarking tool.
- The SQL procedure does not commit independently. The Java caller controls the transaction and commits or rolls back it.

## Notes

This project is a complete educational implementation of the five Set 2 tasks. Run it against a local test database first. It does not include production-grade authentication, authorization, audit logging, or a real connection pool.
