class duck{
    private int size;
    private static int duckcount;

    public duck(){
        duckcount++;
        System.out.println(duckcount);
    }
    public void setSize(int s){
        size = s;
    }
    public int getSize(){
        return size;
    }
}
public class staticVariable {
   public static void main(String[] args){
    duck d1 = new duck();
    duck d2 = new duck();
    duck d3 = new duck();
   }


}
