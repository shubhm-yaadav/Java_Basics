import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class practicejukeBox3 {
    public static void main(String[] args) {
        new practicejukeBox3().go();
    }

    public void go(){
        List<songV3> songLists = mokeSong.getsongV2();
        System.out.println(songLists);
        Collections.sort(songLists);
        System.out.println(songLists);

    }
}

class songV3 implements Comparable<songV3>{
    private String title;
    private String artist;
    private int bpm;

    public int compareTo(songV3 s){
        return title.compareTo(s.getTitle());
    }
    
    songV3(String title, String artist, int bpm){
        this.title = title;
        this.artist = artist;
        this.bpm = bpm;
    }

    public String getTitle(){
        return title;
    }
    public String getArtist(){
        return artist;
    }
    public int getBpm(){
        return bpm;
    }
    public String toString(){
        return title;
    }
}

class mokeSong{
    public static List<songV3> getsongV2(){
        List<songV3> songs = new ArrayList<>();
        songs.add(new songV3("milo ho tum hamse ", "arjit", 90));
        songs.add(new songV3("tu jane na ", "rohan", 50));
        songs.add(new songV3("maan meri jaan", "sumit", 60));
        songs.add(new songV3("mai tera hua", "shyam", 40));
        songs.add(new songV3("dil ne ye ", "udit", 95));
        songs.add(new songV3("man meri jaan", "rahul", 60));
        return songs;
    }
}

