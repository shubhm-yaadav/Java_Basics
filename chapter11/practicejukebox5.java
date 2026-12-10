import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class practicejukebox5 {
    public static void main(String[] args) {
        new practicejukebox4().go();
    }

    public void go(){
        List<songV3> songLists = mokeSong.getsongV2();
        System.out.println(songLists);

        TitleCompare titleCompare = new TitleCompare();
        songLists.sort(titleCompare);
        System.out.println(songLists);

        ArtistCompare artistCompare = new ArtistCompare();
        songLists.sort(artistCompare);
        System.out.println(songLists);

    }
}

class ArtistCompare implements Comparator<songV3>{
    public int compare (songV3 one, songV3 two){
        return one.getArtist().compareTo(two.getArtist());
    }
}

class TitleCompare implements  Comparator<songV3>{
    public int compare(songV3 one, songV3 two){
        return one.getTitle().compareTo(two.getTitle());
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
        songs.add(new songV3("na kar tu ", "rohan", 50));
        songs.add(new songV3("jaan ban gaye", "sumit", 60));
        songs.add(new songV3("hua ye kya", "shyam", 40));
        songs.add(new songV3("dil ne ye ", "udit", 95));
        songs.add(new songV3("teri meri kahani", "rahul", 60));
        return songs;
    }
}





