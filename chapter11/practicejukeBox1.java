import java.util.*;
import java.util.ArrayList;
import java.util.List;



public class practicejukeBox1 {
    public static void main(String[] args) {

       new practicejukeBox1().go();
    }

    public void go(){
        List<String> songLists = mokeSong.getSongStrings();
        System.out.println(songLists);
        Collections.sort(songLists);
        System.out.println(songLists);
    }
}

class mokeSong{

    public static List<String> getSongStrings(){
        List<String> songs = new ArrayList<>();
        songs.add("teri meri kahani");
        songs.add("mile ho tum hamse");
        songs.add("kese bataye");
        songs.add("shankar shankat harana");
        songs.add("har pall meri yaad");
        songs.add("tu jane na");
        return songs;
    }
}
