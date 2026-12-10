// ## QUESTION 1: Student Performance Analyzer

// **Scenario:** A college wants to develop a Java application to analyze student performance.

// Create a Student class with the following properties:
// - name
// - rollNumber
// - marks (array of 5 subjects)

// Requirements:

// 1. Create a constructor to initialize student details.
// 2. Create methods to:
//    - Calculate total marks.
//    - Calculate percentage.
//    - Find the highest mark.
//    - Determine whether the student passed or failed.
// 3. Use an enhanced for loop to calculate total marks.
// 4. Create an array of 5 Student objects.
// 5. Display each student's complete performance report.
// 6. Use `String.format()` to display percentage up to two decimal places.
// 7. Override `toString()` to display student information.

// Concepts: Classes, objects, constructors, arrays, references, methods, enhanced for loop, toString(), String.format().

// ---

//student class...
class student{
    String name;
    int rollNumber;
    int[] marks = new int[5];

    // constructor of the class 
    student(String name, int rollNumber, int[]marks){
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // total marks method 
    
    public int totalMarks(){
        int totalmarks = 0;
        for (int i = 0; i < marks.length; i++){
            totalmarks += marks[i];
        }
        return totalmarks;
    }

    //percentage method
    public double percentge(){
        double percent = (totalMarks() / 500.0) * 100;
        return percent;
    }

    // higest marks 
    public int higestmarks(){
        int higestm = marks[0];
        for(int i = 0; i < marks.length; i++){
            if (higestm < marks[i]) {
                higestm = marks[i];  
            }
        }
        return higestm;
    }

    // student pased or failed
    public String studentresult(){
        if (totalMarks() >= 250){
            return "pass";
        }else{
            return "fail";
        }
    }

    public String toString(){
        return "Name is " +name +"," 
                +" rollNumber " +rollNumber 
                +", total Marks is : " +totalMarks()
                +", percntage is : " +percentge()
                +", higest marks : "+higestmarks()
                +", student result : " +studentresult();
               
    }

}

public class StudentPerformanceAnalyzer {
    public static void main(String[] args) {
        student[] stud = new student[5];
        stud[0] = new student("shubham", 19 , new int[]{28,54,6,3,7});
        stud[1] = new student("Rahul", 20,
                new int[]{70,80,60,75,85});

        stud[2] = new student("Aman", 21,
                new int[]{80,90,85,70,95});

        stud[3] = new student("Rohit", 22,
                new int[]{45,55,65,75,85});

        stud[4] = new student("Priya", 23,
                new int[]{90,85,95,80,75});

        for (student s : stud){
            System.out.println(s);
            System.out.println();
        }
        
    }
}
