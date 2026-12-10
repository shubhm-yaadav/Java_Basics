
// import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;



class songV2{
    private String title;
    private String artist;
    private int bpm;
    
    public songV2(String title, String artist, int bpm){
        this.title = title;
        this.artist = artist;
        this.bpm = bpm;
    }
}

class mokeCode{
    public static  List<String> getSongString(){
         List<String> song = new ArrayList<>();
         song.add("mere bhole sambhu");
         song.add("tum hi ho");
         song.add("mere naal tu");
         song.add("aye mere watan ke");
         return song;
    }  

    
}
public class listcheking {
    public static void main(String[] args) {
        new listcheking().go();
}

public void go(){
    List<String> songList = mokeCode.getSongString();
    System.out.println(songList);
    Collections.sort(songList);
    System.out.println(songList);
}
}
