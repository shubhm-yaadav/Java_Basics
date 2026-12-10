// Q9. Create an abstract class Vehicle with:
// 1. An instance variable brand.
// 2. A constructor.
// 3. A concrete method displayBrand().
// 4. An abstract method start().
// Create two child classes Car and Bike and implement start() in both classes. Explain why we cannot create an object of Vehicle.


abstract class vehical{
    String brand;

    public vehical(String brand){
        this.brand = brand;
    }

    public void displayBrand(){
         System.out.println("the brand is "+ brand);
    }

    abstract void start();
}

class car extends vehical{

    car(String brand){
        super(brand);
    }

    void start(){
        System.out.println("your vehical is start");
    }
}
public class usingabstract {
   public static void main(String[] args) {
    vehical vehical = new car("maruti suzuki");
    vehical.start();
   } 
}
