public class wraperClassImplication {
    private Integer i;
    private int j;

    public static void main(String[] args) {
        wraperClassImplication impl = new wraperClassImplication();
        impl.go();
    }
    public void go(){
        j = i;
        System.out.println(i);
        System.out.println(j);
    }

}
