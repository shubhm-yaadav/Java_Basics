// Create a parent class Employee with name, employeeId and salary. Create two child classes: Developer and Manager.
// 1. Create an ArrayList<Employee>.
// 2. Add three Developer objects.
// 3. Add two Manager objects.
// 4. Display all employees using a loop.

import java.util.ArrayList;

abstract class employee{
    String name;
    int employee_id;
    int Salary;

    
}

class Developer extends employee{
    public Developer(String name, int employee_id, int Salary){
        this.name = name;
        this.employee_id = employee_id;
        this.Salary = Salary;
    }
}

class manager extends employee{

}
public class employeeTest {
    public static void main(String[] args) {
        ArrayList<employee> list = new ArrayList<>();
        list.add(new Developer("shubham",3838,8836));
        list.add(new Developer("rahul",836,39838));
        list.add(new Developer("rohan",8379,938873));

        for (employee employee : list) {
            System.out.println("Employee name is " +employee.name);
            System.out.println("employee id is "+employee.employee_id);
            System.out.println("employee salary is "+employee.Salary);
            System.out.println();
        }
    }
}
