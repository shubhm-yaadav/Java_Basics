import java.util.ArrayList;

public class practiceArrayList {
    public static void main(String[] args){

        ArrayList<String> list = new ArrayList<String>();

        list.add(0, "shubham");
        list.add(1,"rohit");
        list.add(2,"gaurav");

        list.remove(2);

        System.out.println(list);
        System.out.println(list.size());

    }
}
