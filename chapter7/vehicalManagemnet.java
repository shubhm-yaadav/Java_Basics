// Q2. Vehicle Management

// Create a parent class Vehicle with:
// - String brand
// - int speed
// - void start()
// - void stop()
// Create two child classes:
// - Car
// - Bike
// Each child class should have its own method:
// - Car → openTrunk()
// - Bike → kickStart()
// Create objects of both classes and access parent and child methods.


abstract class vehical{
    String brand;
    int speed;

    public static void start(){
        System.out.println("the vehical is started ");
    }

    public static void stop(){
        System.out.println("the vehical is stoped ");
    }
}

class car extends vehical{
    
    public static void openTrunk(){
        System.out.println("the trunk is now open");
    }
}

class bike extends vehical{

    public static void kickStart(){
        System.out.println("the bike is now started");
    }
}
public class vehicalManagemnet {
    public static void main(String[] args) {
        
        car c = new car();
        c.openTrunk();
        c.start();

        bike b = new bike();
        b.kickStart();
        b.brand = "hero";

        System.out.println(b.brand);
    }
}
