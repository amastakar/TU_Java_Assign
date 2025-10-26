package tu.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.concurrent.ExecutionException;

import org.junit.jupiter.api.Test;

import tu.assign.CompletableFutureExample;

public class CompletableFutureExampleTest 
{

    @Test
    public void testExecuteTasksCompletesSuccessfully() throws ExecutionException, InterruptedException {
        CompletableFutureExample example = new CompletableFutureExample();

        // When
        String result = example.executeTasks();

        // Then
        assertEquals("All tasks completed successfully", result,
                "The CompletableFuture chain should complete successfully.");
    }
}
