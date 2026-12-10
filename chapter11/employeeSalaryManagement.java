// **Scenario:** A company wants to calculate salaries for different types of employees.

// Create the following classes:
// - Employee
// - FullTimeEmployee
// - PartTimeEmployee
// - Intern

// Requirements:

// 1. Employee should contain name, employeeId, and basicSalary.
// 2. Create a parameterized constructor.
// 3. Use inheritance to create the three child classes.
// 4. Create a method named `calculateSalary()`.
// 5. Override `calculateSalary()` in each child class.
// 6. Overload a method named `calculateBonus()` using different parameters.
// 7. Store all employees in an `ArrayList<Employee>`.
// 8. Use a loop to display all employee salaries.
// 9. Create a static variable to count the total number of employees.
// 10. Use a static final variable for the company name.

// Concepts: Inheritance, polymorphism, overriding, overloading, constructors, ArrayList, static, final.

import java.util.ArrayList;

public class employeeSalaryManagement {
   public static void main(String[] args) {
    ArrayList<Employee> employeeList = new ArrayList<>();
    employeeList.add(new FullTimeEmployee("shubham", 0, 1000.00));
    employeeList.add(new FullTimeEmployee("rahul", 1, 83473.83));
    
    for(Employee i : employeeList){
        System.out.println("Name " +i.name);
        System.out.println("Employee id "+i.employeeId);
        System.out.println("basicSalary " +i.basicSalary);
        System.out.println("salary in year "+i.calculateSalary());
        System.out.println();
    }
   } 
}

abstract class Employee{
    String name;
    int employeeId;
    double basicSalary;

    Employee(String name, int employeeId, double basicSalary){
        this.name = name;
        this.employeeId = employeeId;
        this.basicSalary = basicSalary;
    }

    abstract public double calculateSalary();
}

class FullTimeEmployee extends Employee{
    FullTimeEmployee(String name, int employeeId, double basicSalary){
        super(name, employeeId,basicSalary);
    }

    public double calculateSalary(){
        return basicSalary * 12;
    }
}

class PartTimeEmployee extends Employee{
    PartTimeEmployee(String name, int employeeId, double basicSalary){
        super(name, employeeId, basicSalary);
    }

    public double calculateSalary(){
        return basicSalary * 600 * 40;
    }
}

class Intern extends Employee{
    Intern(String name, int employeeId, double basicSalary){
        super(name, employeeId, basicSalary);
    }

    public double calculateSalary(){
        return basicSalary;
    }
}
