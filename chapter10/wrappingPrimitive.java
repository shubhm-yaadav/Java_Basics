public class wrappingPrimitive {
    public static void main(String[] args) {
         int i = 244;

         Integer iwrap = new Integer(i);
        System.out.println(iwrap);
         int unwrap = iwrap.intValue();
         System.out.println(unwrap);
    }
}
