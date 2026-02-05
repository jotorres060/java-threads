package com.jotorres.threads.parallelism;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ParallelismExample {
    public static void main(String[] args) {
        ExecutorService fixed = Executors.newFixedThreadPool(3);
        long starTime = System.currentTimeMillis();

        fixed.submit(() -> task("Task A"));
        fixed.submit(() -> task("Task B"));
        fixed.submit(() -> task("Task C"));
        fixed.shutdown();

        try {
            if(!fixed.awaitTermination(1, TimeUnit.MINUTES)) {
                System.out.println("Tasks delayed, forcing system exit...");
                fixed.shutdown();
            }
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Total time: " + (endTime - starTime) + "ms");
    }

    public static void task(String name) {
        System.out.println("Executing task ".concat(name).concat(" in Thread ").concat(Thread.currentThread().getName()));
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Task completed in Thread: ".concat(Thread.currentThread().getName()));
    }
}
