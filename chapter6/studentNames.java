// Q1. Student Names
// - Create an ArrayList<String>.
// - Add 5 student names.
// - Print all student names.
// - Print the total number of students.

import java.util.ArrayList;
class student{
    String name;
}
public class studentNames {
    public static void main(String[] args) {
        ArrayList<student> arr = new ArrayList<student>();
        student s1 = new student();
        s1.name = "shubham";
        arr.add(s1);

        student s2 = new student();
        s2.name = "prem";
        arr.add(s2);

        student s3 = new student();
        s3.name = "ram";
        arr.add(s3);

        // System.out.println(arr);
        for(int s = 0 ; s < arr.size(); s++){
            System.out.println(arr.get(s).name);
        }

        for (student s : arr){
           System.out.println(s.name); 
        }
        System.out.println("the number of student "+arr.size());
    }
}
