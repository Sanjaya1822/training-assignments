package com.bank.concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ThreadBenchmark {
    private static final int TASK_COUNT = 10_000;
    private static final long SIMULATED_IO_MILLIS = 10;

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Tasks: " + TASK_COUNT);
        System.out.println("Simulated I/O delay per task: " + SIMULATED_IO_MILLIS + " ms");
        runBenchmark("Platform threads (fixed pool of 200)",
                Executors.newFixedThreadPool(200));
        runBenchmark("Virtual threads (one per task)",
                Executors.newVirtualThreadPerTaskExecutor());
    }

    private static void runBenchmark(String label, ExecutorService executor)
            throws InterruptedException {
        System.gc();
        long memoryBefore = usedMemory();
        long start = System.nanoTime();

        for (int i = 0; i < TASK_COUNT; i++) {
            executor.submit(() -> {
                try {
                    Thread.sleep(SIMULATED_IO_MILLIS);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        executor.shutdown();
        boolean completed = executor.awaitTermination(2, TimeUnit.MINUTES);
        long elapsedMillis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start);
        long memoryAfter = usedMemory();

        if (!completed) {
            executor.shutdownNow();
            System.out.println(label + ": timed out");
            return;
        }

        System.out.println("\n" + label);
        System.out.println("Elapsed time: " + elapsedMillis + " ms");
        System.out.println("Approx. heap change: "
                + (memoryAfter - memoryBefore) / (1024 * 1024) + " MB");
    }

    private static long usedMemory() {
        Runtime runtime = Runtime.getRuntime();
        return runtime.totalMemory() - runtime.freeMemory();
    }
}
