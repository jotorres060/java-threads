package com.jotorres.threads.thread;

public class ThreadExample extends Thread {
    private String threadName;

    public ThreadExample(String threadName) {
        this.threadName = threadName;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Executing message in " + this.threadName);

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Current thread: " + Thread.currentThread().getName());

        ThreadExample thread1 = new ThreadExample("Thread #1");
        ThreadExample thread2 = new ThreadExample("Thread #2");

        thread1.start();
        thread2.start();
    }
}
