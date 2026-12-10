// Create a Student class with name and rollNumber. Override toString() and equals() methods from the Object class.
// 1. Create two Student objects with identical data.
// 2. Print both objects.
// 3. Compare them using ==.
// 4. Compare them using equals().
// Explain why == and equals() may produce different results.


class Student {
    String name;
    int rollNumber;

    Student(String name, int rollNumber){
        this.name = name;
        this.rollNumber = rollNumber;
    }

    public String toString(){
        return "name of the student is "+ name;
    }

    
    
}
public class studentObj {
    public static void main(String[] args) {
        Student student = new Student();
        student.toString();
    }
}
