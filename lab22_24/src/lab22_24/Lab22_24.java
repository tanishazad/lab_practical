package lab22_24;

public class Lab22_24 {
    public static void main(String[] args) throws InterruptedException {
        SharedCounter counter = new SharedCounter();

        Runnable task = () -> {
            for (int i = 0; i < 100000; i++) {
                counter.increment();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Expected Count : 200000");
        System.out.println("Actual Count   : " + counter.count + " (Data lost due to Race Condition)");
    }
}