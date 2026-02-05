package com.jotorres.threads.concurrence;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ConcurrenceExample {
    public static void main(String[] args) {
        ExecutorService single = Executors.newSingleThreadExecutor();
        long starTime = System.currentTimeMillis();

        single.submit(() -> task("Task A"));
        single.submit(() -> task("Task B"));
        single.submit(() -> task("Task C"));
        single.shutdown();

        try {
            if(!single.awaitTermination(1, TimeUnit.MINUTES)) {
                System.out.println("Tasks delayed, forcing system exit...");
                single.shutdown();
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
