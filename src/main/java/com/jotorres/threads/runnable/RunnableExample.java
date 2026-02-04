package com.jotorres.threads.runnable;

public class RunnableExample implements Runnable {
    private String threadName;

    public RunnableExample(String threadName) {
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

        Thread thread1 = new Thread(new RunnableExample("Thread # 1"));
        Thread thread2 = new Thread(new RunnableExample("Thread # 2"));

        thread1.start();
        thread2.start();
    }
}
