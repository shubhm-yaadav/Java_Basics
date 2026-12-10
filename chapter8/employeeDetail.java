//  Create a parent class Employee with a method calculateSalary(). Create three child classes: FullTimeEmployee, PartTimeEmployee and Intern. Override calculateSalary() in each class. Also overload a method named calculateBonus() using different parameters. Store all employees in an ArrayList<Employee> and display their salaries and bonuses.

import java.util.ArrayList;

abstract class employee{
    int employee_id;
    String name;
    
    public employee(int employee_id , String name){
        this.employee_id = employee_id;
        this.name = name;
    }

     public double calculateSalary(){
        return 0;
     }

     public double calculateBonus(double percentage){
        return calculateSalary() * percentage / 100;

     }

     public double calculateBonus(double percentage, double extraAmount){
        return (calculateSalary() * percentage /100) + extraAmount;
     }

    //  public double total(){
    //     return calculateSalary() + calculateBonus(double percentage);
    //  }

     public void displayDetails(){
        System.out.println("Employee id is " +employee_id);
        System.out.println("Employee name is " +name);
        System.out.println("Salary is " +calculateSalary());
        System.out.println("Bonus is " +calculateBonus(10));
        System.out.println("Bonus with extaraAmount " +calculateBonus(10, 100));
        System.out.println();
     }
}

class fullTimeEmployee extends employee{

    public fullTimeEmployee (int employee_id, String name){
        super(employee_id, name);
     }
     
     public double calculateSalary(){
        return 50000;
     }
}


class partTimneEmployee extends employee{

    public partTimneEmployee(int employee_id, String name){
       super(employee_id, name);
    }

     public double calculateSalary(){
        return 30000;
     }
}

class intern extends employee{

    public intern(int employee_id, String name){
        super(employee_id, name);
    }

    public double calculateSalary(){
        return 10000;
    }
}
public class employeeDetail {
    public static void main(String[] args) {

        ArrayList<employee> list = new ArrayList<>();

        list.add(new fullTimeEmployee(1, "shubham"));
        list.add(new fullTimeEmployee(2,"rohan"));

        for (employee employe : list){
            employe.displayDetails();
            employe.calculateSalary();
        }   
}
}