class Duck{
    int Size;

    public Duck(int duckSize){
       
        System.out.println("Quack");
         Size = duckSize;
         System.out.println("size is " +Size);
        
    }
}

public class constructorParameter {
    public static void main(String[] args){
        Duck duckSize = new Duck(2);
    }
}
