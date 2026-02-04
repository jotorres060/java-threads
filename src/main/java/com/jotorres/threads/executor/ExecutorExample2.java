package com.jotorres.threads.executor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorExample2 {
    public static void main(String[] args) {
        Runnable task = () -> {
            System.out.println("Executing task in Thread: ".concat(Thread.currentThread().getName()));

            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }

            System.out.println("Task completed in Thread: ".concat(Thread.currentThread().getName()));
        };

        System.out.println("=== newFixedThreadPool");
        // Defines the number of threads
        ExecutorService fixed = Executors.newFixedThreadPool(2);
        for (int i = 1; i < 4; i++) {
            fixed.execute(task);
        }
        fixed.shutdown();

        System.out.println("=== newCachedThreadPool");
        // Creates threads as needed
        ExecutorService cached = Executors.newCachedThreadPool();
        for (int i = 1; i < 4; i++) {
            cached.execute(task);
        }
        cached.shutdown();

        System.out.println("=== newSingleThreadExecutor");
        // Only one thread
        ExecutorService single = Executors.newSingleThreadExecutor();
        for (int i = 1; i < 4; i++) {
            single.execute(task);
        }
        single.shutdown();
    }
}
