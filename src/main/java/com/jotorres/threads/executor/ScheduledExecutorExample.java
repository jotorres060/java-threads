package com.jotorres.threads.executor;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledExecutorExample {
    public static void main(String[] args) {
        ScheduledExecutorService executor = Executors.newScheduledThreadPool(1);
        Runnable task = new Runnable() {
            int counter = 0;

            @Override
            public void run() {
                System.out.println("Sending reminder...");
                counter++;

                if (counter > 2) {
                    System.out.println("All reminders were sent");
                    executor.shutdown();
                }
            }
        };

        executor.scheduleAtFixedRate(task, 0, 3, TimeUnit.SECONDS);
    }
}
