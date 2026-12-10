import java.util.ArrayList;


class Egg{

}
public class usingArrayList {

    public static void main(String[] args) {
     
        // Arraylist with objects.................................
        ArrayList<Egg> myList = new ArrayList<Egg>();

        Egg hen = new Egg();
        myList.add(hen);

        
        Egg duck = new Egg();
        myList.add(duck);

        int size = myList.size();
        System.out.println(size);

        myList.remove(duck);

        int size2 = myList.size();
        System.out.println(size2);


        // ArrayList with non-primitive Integer.................................

        ArrayList<Integer> myList1 = new ArrayList<Integer>();
        int a = 10;
        myList1.add(a);

        System.out.println("Size of integer "+ myList1.size());

        // String.................
        
        ArrayList<String> myList2 = new ArrayList<String>();
        String name = "shubham";
        myList2.add(name);

        System.out.println("Size of String "+ myList2.size());
        System.out.println(myList2.contains(name));
         
    }
    
    
}
