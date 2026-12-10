class Duck{
    int Size;
    public Duck(){
        System.out.println("Quack");
    }
   
    public Duck(int duckSize){
        // Size = duckSize;
        System.out.println(duckSize);
    }
}

public class constructorParameterOverloaded {
    public static void main(String[] args){
        Duck  myDuck = new Duck(21);
    }
}
