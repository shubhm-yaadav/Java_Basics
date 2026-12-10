class Animal{
   public Animal(){
    System.out.println("Making an animmal..");
   } 
}

class Hippo extends Animal{
    public Hippo(){
        // super();
        System.out.println("Making an Hippo..");
        
    }
}

public class superclassConstructor {
    public static void main(String[] args) {
        Hippo newHippo = new Hippo();
    }
}
