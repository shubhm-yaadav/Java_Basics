abstract class Animal{
    private String name;

    public String getName(){
        return name;
    }
    public Animal(String theName){
        name = theName;
    }
}
class Hippo extends Animal{
   public Hippo(String name){
    super(name);
   } 
}

public class consstructorArgument {
    public static void main(String[] args){
        Hippo myhippo = new Hippo("buffy");
        System.out.println(super());
    }
}
