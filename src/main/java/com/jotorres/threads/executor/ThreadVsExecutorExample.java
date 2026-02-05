package com.jotorres.threads.executor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadVsExecutorExample {
    public static void main(String[] args) {
        System.out.println("=== Thread");
        // Create X number of threads based on how many tasks are running
        for (int i = 1; i <= 10; i++) {
            new Thread(
                    () -> System.out.println("Executing task in Thread: ".concat(Thread.currentThread().getName()))
            ).start();
        }

        System.out.println("\n=== ExecutorService");
        // Create only the number of threads specified in ThreadPool
        ExecutorService executorService = Executors.newFixedThreadPool(2);
        for (int i = 1; i <= 10; i++) {
            executorService.execute(
                    () -> System.out.println("Executing task in Thread: ".concat(Thread.currentThread().getName()))
            );
        }
        executorService.shutdown();
    }
}
