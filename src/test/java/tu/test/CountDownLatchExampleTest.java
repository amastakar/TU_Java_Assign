package tu.test;


import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;

import org.junit.jupiter.api.Test;

import tu.assign.CountDownLatchExample;



public class CountDownLatchExampleTest {

    @Test
    public void testT5StartsAfterOthersFinish() throws InterruptedException 
    {
        CountDownLatchExample example = new CountDownLatchExample();

        Map<String, CountDownLatchExample.ExecutionLog> logMap = example.executeTasks();

        // Verify logs exist
        assertNotNull(logMap.get("T5"), "T5 log should be present");

        long t5Start = logMap.get("T5").start;

        // Verify T5 starts after all T1–T4 finish
        for (int i = 1; i <= 4; i++) {
            String threadName = "T" + i;
            assertNotNull(logMap.get(threadName), threadName + " log missing");

            long end = logMap.get(threadName).end;
            assertTrue(end <= t5Start,
                    "T5 should start after " + threadName + " finished (" +
                            "T5 start=" + t5Start + ", " + threadName + " end=" + end + ")");
        }

        System.out.println("CountDownLatchExample => Verified: T5 started only after T1–T4 finished.");
    }
}
