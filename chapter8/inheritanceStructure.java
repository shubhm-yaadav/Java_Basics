import java.util.ArrayList;

class Animal {
     String picture;
     String food;
     String hunger;
     
     public void makeNoise(){
        // .......
     }
     public void eat(){
        // .......
     }
     public void sleep(){
        // ......
     }
     public void roam(){
        // .........
     }
}

class Feline extends Animal{
    
    public void roam(){
        // ..........
    }
}

class Hippo extends Animal{

    public void makeNoise(){
        // ..........
    }
    public void eat(){
        //...........
    }
}

class canine extends Animal{
    public void roam(){
        // .......
    }
}

class Lion extends Feline{
    public void makeNoise(){
        // ..........   
    }
    public void eat(){
        // ........
    }
}

class Tiger extends Feline{
    public void makeNoise(){
        // ..........   
    }
    public void eat(){
        // ........
    }
}

class Cat extends Feline{
    public void makeNoise(){
        // ..........   
    }
    public void eat(){
        // ........
    }
}

class Dog extends canine{
    public void makeNoise(){
        // ..........   
    }
    public void eat(){
        // ........
    }
}

class wolf extends canine{
    public void makeNoise(){
        // ..........   
    }
    public void eat(){
        // ........
    }
}

public class inheritanceStructure {
    // void main(){
    //     System.out.println("all fine");
    // }

    public static void main(String[] args) {
     ArrayList<Object> myArraylist = new ArrayList<Object>();
     Dog myDog = new Dog();
     myArraylist.add(myDog);

        // public void go() {
        //     Dog aDog = new Dog();
        //     Object sameDog = getObject(aDog);
        // }
        public Object getObject(Object o) {
            return o;
        }

            Object o = al.get(index);
            Dog d = (Dog) o;
            d.roam();
}
}

