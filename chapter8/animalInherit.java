// Create a parent class Animal with a method makeSound(). Create three child classes: Dog, Cat and Cow. Override makeSound() in each class. Create objects and call their methods.


abstract class Animal{
    public void makeSound(){
        System.out.println("animal make sound");
    }
}

class Dog extends Animal{
    public void makeSound(){
        System.out.println("bhaww bhaww");
    }
}

class cat extends Animal{
    public void makeSound(){
        System.out.println("mew mew");
    }

}
class cow extends Animal{
    public void makeSound(){
        System.out.println("mow mow");
    }
}

public class animalInherit {
    public static void main(String[] args) {
        Animal sound = new cat();
        sound.makeSound();
    }
}
