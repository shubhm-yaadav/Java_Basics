// Q3. Create a Calculator class with four methods named add():
// 1. Add two integers.
// 2. Add three integers.
// 3. Add two double values.
// 4. Add one integer and one double.
// Explain how Java decides which method to call.

class calse{
    public static int add(int a, int b){
        return a + b;
    }

    public static int add(int a, int b , int c){
        return a + b + c;
    }

    public static double add(double a, double b){
        return a + b;
    }

    public static double add(int a, double b){
        return a + b;
    }
}
public class calculater {
    public static void main(String[] args) {
        System.out.println(calse.add(20.23, 93.83));
    }
}
