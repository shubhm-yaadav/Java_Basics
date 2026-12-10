// Create a class named `Student` with the following properties:

// - `String name`
// - `int rollNumber`
// - `double marks`

// Requirements:

// 1. Create a constructor to initialize all properties.
// 2. Create getters and setters.
// 3. Override the `toString()` method.
// 4. Create at least 8 Student objects.
// 5. Store all Student objects in an `ArrayList<Student>` using the diamond operator (`<>`).

import java.util.ArrayList;

class Student{
    String name;
    int rollNumber;
    double marks;

    // constructor 
    Student(String name, int rollNumber, double marks){
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // getters method 
    public String getName(){
        return name;
    }
    public int getrollNumber(){
        return rollNumber;
    }
    public double getMarks(){
        return marks;
    }

    public void setName(String name){
        this.name = name;
    }

}
public class studentManagementSystem {
    public static void main(String[] args) {

        new studentManagementSystem().details().sort();
        for (Student s : new studentManagementSystem().details()){
            
            System.out.println("name : " +s.getName());
        }
    }

    public ArrayList<Student> details(){
        ArrayList<Student> student = new ArrayList<>();
        student.add(new Student("shubhm_yaadav", 1, 500.00));
        student.add(new Student("rohit", 1, 495.43));
        student.add(new Student("rohit", 1, 495.43));
        student.add(new Student("rohit", 1, 495.43));
        student.add(new Student("rohit", 1, 495.43));
        student.add(new Student("rohit", 1, 495.43));
        student.add(new Student("rohit", 1, 495.43));
        student.add(new Student("rohit", 1, 495.43));
        return student;
    }
}
