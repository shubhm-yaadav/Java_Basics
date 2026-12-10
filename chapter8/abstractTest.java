// Create an abstract class Person containing name, age and an abstract method showDetails(). Create an interface Skills containing displaySkills(). Create a Student class that extends Person and implements Skills. Implement both methods.

abstract class person {

    String name;
    int age; 

     person(String name, int age){
        this.name = name;
        this.age = age;
     }

    abstract void showDetails();
}

interface Skills{

    void displaySkill();

}

class student extends person implements Skills {

    student(String name, int age){
        super(name,age);
    }

    void showDetails(){
        System.out.println("your name is " +name);
        System.out.println("your age is "+ age);
    }

    public void displaySkill(){
        System.out.println("your skill  is coding");
    }

}
public class abstractTest {
    public static void main(String[] args) {
        student student = new student("shubham", 23);
        student.showDetails();
        student.displaySkill();
    }
}
