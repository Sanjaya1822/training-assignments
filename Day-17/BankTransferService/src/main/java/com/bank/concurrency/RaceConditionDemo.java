package com.bank.concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

public class RaceConditionDemo {
    private long unsafeBalance;
    private long synchronizedBalance;
    private final AtomicLong atomicBalance = new AtomicLong();

    public void unsafeDeposit() {
        unsafeBalance++;
    }

    public synchronized void synchronizedDeposit() {
        synchronizedBalance++;
    }

    public void atomicDeposit() {
        atomicBalance.incrementAndGet();
    }

    public static void main(String[] args) throws InterruptedException {
        RaceConditionDemo account = new RaceConditionDemo();
        int threads = 8;
        int depositsPerThread = 100_000;
        int expected = threads * depositsPerThread;

        ExecutorService executor = Executors.newFixedThreadPool(threads);
        for (int i = 0; i < threads; i++) {
            executor.submit(() -> {
                for (int j = 0; j < depositsPerThread; j++) {
                    account.unsafeDeposit();
                    account.synchronizedDeposit();
                    account.atomicDeposit();
                }
            });
        }

        executor.shutdown();
        if (!executor.awaitTermination(1, TimeUnit.MINUTES)) {
            executor.shutdownNow();
            throw new IllegalStateException("Race-condition tasks timed out.");
        }

        System.out.println("Expected balance      : " + expected);
        System.out.println("Unsafe balance        : " + account.unsafeBalance);
        System.out.println("Synchronized balance  : " + account.synchronizedBalance);
        System.out.println("AtomicLong balance    : " + account.atomicBalance.get());
        System.out.println("Note: unsafe result varies and may occasionally equal expected.");
    }
}
