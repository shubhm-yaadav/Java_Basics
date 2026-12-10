
public class usingStringFormat {
    public static void main(String[] args) {
        
        int a = 374840033;
        double ab = 34874.9334;
        String b = String.format("%,d", a);
        String c = String.format("my rank is %.3f", ab);
        System.out.println(c);
    }
}
