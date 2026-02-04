package com.jotorres.threads;

public class Main {
    public static void main(String[] args) {
        System.out.println("Thread & Runnable");
        // Thread extends, while Runnable implements
        // We can have multiple interfaces, but only extend one class
        // In most cases, it's better to use Runnable
        // In Runnable, the task is created and then executed in a thread
    }
}
