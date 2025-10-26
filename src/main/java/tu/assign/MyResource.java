package tu.assign;

import java.io.IOException;

//Custom resource implementing AutoCloseable
class MyResource implements AutoCloseable {
 private String name;
 private boolean closed = false;

 public MyResource(String name) {
     this.name = name;
     System.out.println(name + " opened.");
 }

 public void doSomething() {
     if (closed) {
         throw new IllegalStateException(name + " is closed and cannot perform operations.");
     }
     System.out.println(name + " performing an operation.");
 }

 @Override
 public void close() throws IOException {
     System.out.println(name + " closing.");
     closed = true;
     // Simulate potential resource release logic
     // For example, closing a file stream or database connection
 }

 public boolean isClosed() {
     return closed;
 }
}