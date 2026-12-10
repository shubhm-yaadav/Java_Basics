// Q3. Employee Salary

// Create a parent class Employee with:
// - int employeeId
// - String name
// - double salary
// Create a child class Manager with:

// - double bonus

// Add a method calculateTotalSalary() that returns salary + bonus.

// Create a Manager object and display the total salary.

class employee{
    int employeeId;
    String name;
    double salary;

}

class manager extends employee{
    double bonus;

    public double calculateTotalSalary(){
        return salary + bonus;
    }
}
public class employeSalary {
    public static void main(String[] args) {
         manager m = new manager();
         m.salary = 239370;
         m.bonus = 2038;
         System.out.println("the salary is " +m.salary);
         System.out.println("the name is "+m.bonus);
        System.out.println( "the total salary is " +m.calculateTotalSalary());
    }
}
