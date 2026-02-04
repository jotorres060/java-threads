package com.jotorres.threads.executor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorExample {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        executor.execute(() -> System.out.println("Executing task A in Thread: ".concat(Thread.currentThread().getName())));
        executor.execute(() -> System.out.println("Executing task B in Thread: ".concat(Thread.currentThread().getName())));
        executor.execute(() -> System.out.println("Executing task C in Thread: ".concat(Thread.currentThread().getName())));
        executor.shutdown();
    }
}
