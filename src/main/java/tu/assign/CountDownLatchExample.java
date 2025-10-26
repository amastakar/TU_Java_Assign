package tu.assign;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;

public class CountDownLatchExample {

    // To capture when threads start and finish
    public static class ExecutionLog {
        public long start;
        public long end;
    }

    /**
     * Runs T1–T4 first, then T5 after all others complete.
     * Returns timestamps for all threads for verification.
     */
    public Map<String, ExecutionLog> executeTasks() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(4);
        Map<String, ExecutionLog> logMap = new ConcurrentHashMap<>();

        Runnable worker = () -> {
            String lsThreadName = Thread.currentThread().getName();
            ExecutionLog log = new ExecutionLog();
            log.start = System.currentTimeMillis();
            logMap.put(lsThreadName, log);

            System.out.println(lsThreadName + " started.");
            try {
                Thread.sleep((long) (Math.random() * 1000 + 500)); // simulate some work
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            log.end = System.currentTimeMillis();
            System.out.println(lsThreadName + " finished.");
            latch.countDown();
        };

        // Start T1–T4
        for (int i = 1; i <= 4; i++) {
            new Thread(worker, "T" + i).start();
        }

        // Start T5 (waits for latch)
        Thread t5 = new Thread(() -> {
            try {
                latch.await(); // wait until T1–T4 complete
                String lsT5Name = "T5";
                ExecutionLog log = new ExecutionLog();
                log.start = System.currentTimeMillis();
                logMap.put(lsT5Name, log);

                System.out.println(lsT5Name + " started after all others finished.");
                Thread.sleep(500);
                log.end = System.currentTimeMillis();
                System.out.println(lsT5Name + " finished.");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "T5");

        t5.start();
        t5.join(); // wait for T5 to finish

        return logMap;
    }
}
