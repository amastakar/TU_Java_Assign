package tu.assign;

import java.util.concurrent.CountDownLatch;

public class ThreadSequenceExample {

    public static void main(String[] args) throws InterruptedException {

        // Latch initialized with count = 4 (for T1, T2, T3, T4)
        CountDownLatch latch = new CountDownLatch(4);

        // Create threads T1–T4
        Runnable worker = () -> {
            String threadName = Thread.currentThread().getName();
            System.out.println(threadName + " started.");
            
            long llongMS = 5 * 1000 + 1000 ;

            try {
                // Simulate some work
                Thread.sleep(llongMS); // (long) (Math.random() * 2000 + 1000)
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            System.out.println(threadName + " finished.");
            latch.countDown();  // Decrement the latch count
        };

        // Start threads T1–T4
        for (int i = 1; i <= 4; i++) {
            new Thread(worker, "T" + i).start();
        }

        // T5 waits for all others to finish
        Thread t5 = new Thread(() -> {
            try {
                latch.await();  // Wait until count reaches zero
                System.out.println("T5 started after all other threads finished.");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            // Simulate some work for T5
            try {
            	System.out.println("T5 sleeps for 5 secs.");
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            System.out.println("T5 finished.");
        }, "T5");

        t5.start();
    }
}
