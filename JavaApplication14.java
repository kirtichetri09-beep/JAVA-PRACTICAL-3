package javaapplication14;

// Define a custom exception class
class CustomException extends Exception {

    public CustomException(String message) {
        super(message);
    }
}


// Class that uses the custom exception
class ExceptionDemo {

    public void performTask(int value) throws CustomException {

        if (value < 0) {
            throw new CustomException("Value cannot be negative");
        }
        else if (value > 100) {
            throw new CustomException("Value cannot exceed 100");
        }
        else {
            System.out.println("Task performed successfully");
        }
    }
}


// Main class
public class JavaApplication14 {

    public static void main(String[] args) {

        ExceptionDemo demo = new ExceptionDemo();


        // Test 1
        try {
            demo.performTask(50);
        }
        catch (CustomException e) {
            System.out.println("Custom Exception Caught: " + e.getMessage());
        }


        // Test 2
        try {
            demo.performTask(-10);
        }
        catch (CustomException e) {
            System.out.println("Custom Exception Caught: " + e.getMessage());
        }


        // Test 3
        try {
            demo.performTask(120);
        }
        catch (CustomException e) {
            System.out.println("Custom Exception Caught: " + e.getMessage());
        }
    }
}