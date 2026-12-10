import java.util.*;

public class practicejukeBox2 {
    public static void main(String[] args) {
        new practicejukeBox2().go();
    }

    public void go(){
        List<songV2> songLists = mokeSong.getsongV2();
        System.out.println(songLists);
        Collections.sort(songLists);

    }
}

class songV2{
    private String title;
    private String artist;
    private int bpm;

    songV2(String title, String artist, int bpm){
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
    public static List<songV2> getsongV2(){
        List<songV2> songs = new ArrayList<>();
        songs.add(new songV2("milo ho tum hamse ", "arjit", 90));
        songs.add(new songV2("tu jane na ", "rohan", 50));
        songs.add(new songV2("maan meri jaan", "sumit", 60));
        songs.add(new songV2("mai tera hua", "shyam", 40));
        songs.add(new songV2("dil ne ye ", "udit", 95));
        songs.add(new songV2("man meri jaan", "rahul", 60));
        return songs;
    }
}
