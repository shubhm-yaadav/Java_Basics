// Q1. Create an ArrayList<Integer> and:
// 1. Add 5 integer values.
// 2. Remove the second element.
// 3. Update the first element.
// 4. Print all elements using a for-each loop.
// 5. Find the sum of all elements.
// Explain why we use Integer instead of int in an ArrayList.

import java.util.ArrayList;

public class ArrayListInteger {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(20);
        arr.add(30);
        arr.add(570);
        arr.add(40);
        arr.add(60);
        System.out.println(arr);

        arr.remove(1);
        System.out.println(arr);

        arr.set(1, 69);
        System.out.println(arr);

        int sum = 0;
        for(int i : arr){
            
            System.out.println(i);
            sum += i; 
    }
    System.out.println("total is "+ sum);
        }
}
