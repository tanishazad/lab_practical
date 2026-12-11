package lab19_21;

public class Lab19 {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            System.out.println("Thread Name: " + Thread.currentThread().getName()
                    + " | Priority: " + Thread.currentThread().getPriority());
        });

        Thread t2 = new Thread(() -> {
            System.out.println("Thread Name: " + Thread.currentThread().getName()
                    + " | Priority: " + Thread.currentThread().getPriority());
        });

        t1.setName("High-Priority-Worker");
        t1.setPriority(Thread.MAX_PRIORITY); // 10

        t2.setName("Low-Priority-Worker");
        t2.setPriority(Thread.MIN_PRIORITY); // 1

        t1.start();
        t2.start();
    }
}
