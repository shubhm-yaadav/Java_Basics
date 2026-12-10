package chapter7;

public class inheritanceOfCat {
    tiger catss = new tiger();
    catss.makeSound();
}

class cats{

    public void eat(){

    }

    public void makeSound(){
        System.out.println("rorrrrrrrrr");
    }

}

class tiger extends cats{
    String name;


}
