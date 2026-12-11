package lab12_18;

import java.util.Scanner;

public class Lab12_18 {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        Object lock = new Object();

        System.out.print("Enter sleep duration in milliseconds for Worker-1 (e.g., 600): ");
        long sleepTime = sc.nextLong();

        Thread worker1 = new Thread(() -> {
            try {
                System.out.println("[Worker-1] State while running: " + Thread.currentThread().getState());
                Thread.yield();
                System.out.println("[Worker-1] Going to sleep for " + sleepTime + "ms (TIMED_WAITING)...");
                Thread.sleep(sleepTime);

                synchronized (lock) {
                    System.out.println("[Worker-1] Entering wait() (WAITING)...");
                    lock.wait();
                }
                System.out.println("[Worker-1] Resumed and finished.");
            } catch (InterruptedException e) {
                System.out.println("[Worker-1] Interrupted!");
            }
        }, "Worker-1");

        Thread worker2 = new Thread(() -> {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                System.out.println("[Worker-2] Caught interrupt() signal and exiting.");
            }
        }, "Worker-2");

        // 1. NEW state
        System.out.println("\nWorker-1 before start() : " + worker1.getState());

        // 2. RUNNABLE state
        worker1.start();
        worker2.start();
        System.out.println("Worker-1 after start()  : " + worker1.getState());

        // 3. TIMED_WAITING state
        Thread.sleep(Math.min(200, sleepTime / 2));
        System.out.println("Worker-1 during sleep() : " + worker1.getState());

        // 4. WAITING state
        Thread.sleep(sleepTime);
        System.out.println("Worker-1 during wait()  : " + worker1.getState());

        // Notify Worker-1 and interrupt Worker-2
        synchronized (lock) {
            lock.notify();
        }
        worker2.interrupt();

        // Wait for threads using join()
        worker1.join();
        worker2.join();

        // 5. TERMINATED state
        System.out.println("Worker-1 after join()   : " + worker1.getState());
        System.out.println("Worker-2 after join()   : " + worker2.getState());

    }
}