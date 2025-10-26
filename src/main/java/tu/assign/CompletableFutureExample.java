package tu.assign;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CompletableFutureExample 
{

	public String executeTasks() throws ExecutionException, InterruptedException
	{
        // Define Threads to run before T5, that is T1–T4
        Runnable task = () -> {
            String threadName = Thread.currentThread().getName();
            System.out.println(threadName + " started.");

            long llongSecs = 5 ;
            try {
                // Simulate random work
            	System.out.println("Sleeping "+ llongSecs +" secs..");
                Thread.sleep(llongSecs * 1000); // (long) (Math.random() * 2000 + 1000)
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            System.out.println(threadName + " finished.");
        };

        // Create CompletableFutures for T1–T4
        CompletableFuture<Void> t1 = CompletableFuture.runAsync(task);
        CompletableFuture<Void> t2 = CompletableFuture.runAsync(task);
        CompletableFuture<Void> t3 = CompletableFuture.runAsync(task);
        CompletableFuture<Void> t4 = CompletableFuture.runAsync(task);

        // Combine all four futures
        CompletableFuture<Void> allTasks = CompletableFuture.allOf(t1, t2, t3, t4);

        // T5 starts only after T1–T4 are done
        CompletableFuture<Void> t5 = allTasks.thenRunAsync(() -> {
            System.out.println("T5 started after all other threads finished.");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            System.out.println("CompletableFutureExample => T5 finished.");
        });

        // Wait for T5 to complete
        t5.get();
        
        
        return "All tasks completed successfully";
		
	}
	
	
    public static void main(String[] args) throws ExecutionException, InterruptedException 
    {
    	CompletableFutureExample compFutExamp = new CompletableFutureExample() ;
    	compFutExamp.executeTasks() ;
    	
    }
}
