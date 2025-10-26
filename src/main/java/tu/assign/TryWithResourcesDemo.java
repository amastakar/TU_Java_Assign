package tu.assign;

import java.io.IOException;

public class TryWithResourcesDemo 
{
	
    public static void main(String[] args) 
    {
        MyResource resource1 = null;
        try (MyResource res = new MyResource("Resource A")) {
            resource1 = res; // Assign to external reference to check state later
            res.doSomething();
        } catch (IOException e) {
            System.err.println("Exception during resource operation: " + e.getMessage());
        }

        // Verify if resource1 is closed
        if (resource1 != null) {
            System.out.println("Is Resource A closed after try-with-resources? " + resource1.isClosed());
        }

        System.out.println("\nDemonstrating multiple resources and exception handling:");
        MyResource resource2 = null;
        try (MyResource resB = new MyResource("Resource B");
             MyResource resC = new MyResource("Resource C")) {
            resource2 = resB;
            resB.doSomething();
            // Simulate an error
            throw new RuntimeException("Simulated error during operation.");
        } catch (IOException e) {
            System.err.println("IOException during multiple resource operation: " + e.getMessage());
        } catch (RuntimeException e) {
            System.err.println("RuntimeException during multiple resource operation: " + e.getMessage());
        }

        // Verify if resource2 is closed even after an exception
        if (resource2 != null) {
            System.out.println("Is Resource B closed after exception? " + resource2.isClosed());
        }
    }
}