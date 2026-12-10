// ## Q2. Array of Objects: Employee Salary Report
// **Create:** class `Employee` with `name`, `salary`, `department`.

// **What to do:** in `main`, create `Employee[]` with 5 employees, then write static methods:
// 1. `double averageSalary(Employee[] e)`
// 2. `Employee highestPaid(Employee[] e)`
// 3. `int countInDept(Employee[] e, String dept)`
// 4. `void giveRaise(Employee[] e, double percent)`: increase every salary by that percent

// **Logic:**
// - Highest paid: set `top = e[0]`, loop from index 1, update `top` when `e[i].salary > top.salary`.
// - Compare strings with `.equals()`, not `==`: `e[i].department.equals(dept)`.
// - Raise: `e[i].salary += e[i].salary * percent / 100;`


class Employee{
      String name;
      int Salary;
      String department;

      public Employee(String name, int Salary, String department){
        this.name = name;
        this.Salary = Salary;
        this.department = department;
      }
}
public class employeeSalaryReport {
    public static void main(String[] args) {
        Employee[] e = new Employee[5];
        
        e[0] = new Employee("shubham", 100383, "computer");
        e[1] = new Employee("rohit", 20000, "computer");
        e[2] = new Employee("gaurav", 32938, "computer");
        e[3] = new Employee("rohan", 93839, "mathematics");
        e[4] = new Employee("robin", 39899, "physics");

        

    }
    //return average salary............
    public static double averageSalary(Employee[] e){
            double sum = 0;
            for(int i = 0 ; i < e.length; i++){
                sum += e[i].Salary;
            }
            return sum / e.length;
        }

    public Employee highestPaid(Employee[] e){
        Employee higestpaid = e[0];
        for(int i = 0; i < e.length; i++){
            if (higestpaid.Salary < e[i].Salary) {
                higestpaid = e[i];
            }
        }
        return higestpaid;
    }
}
