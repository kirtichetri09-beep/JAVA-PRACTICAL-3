package javaapplication15;


// Custom exception for invalid salary
class InvalidSalaryException extends Exception {

    public InvalidSalaryException(String message) {
        super(message);
    }
}


// Employee class
class Employee {

    private String employeeName;
    private double salary;


    // Constructor
    public Employee(String employeeName) {
        this.employeeName = employeeName;
    }


    // Method to set salary
    public void setSalary(double salary) throws InvalidSalaryException {

        if (salary < 0) {
            throw new InvalidSalaryException(
                    "Salary cannot be negative"
            );
        }
        else if (salary < 5000) {
            throw new InvalidSalaryException(
                    "Salary must be at least 5000"
            );
        }
        else {
            this.salary = salary;
            System.out.println("Salary added successfully");
        }
    }


    // Display employee details
    public void displayDetails() {

        System.out.println("Employee Name: " + employeeName);
        System.out.println("Salary: " + salary);
    }
}


// Main class
public class JavaApplication15 {

    public static void main(String[] args) {


        Employee emp = new Employee("Amit");


        // Valid salary
        try {

            emp.setSalary(25000);

        }
        catch (InvalidSalaryException e) {

            System.out.println("Error: " + e.getMessage());
        }



        // Invalid salary
        try {

            emp.setSalary(2000);

        }
        catch (InvalidSalaryException e) {

            System.out.println("Error: " + e.getMessage());
        }



        emp.displayDetails();
    }
}