import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class songV2{
    private String title;
    private String artist;
    private int bpm;

    public songV2(String title, String artist, int bpm){
        this.title = title;
        this.artist = artist;
        this.bpm = bpm;
    }

    public String getTitle(){
        return title;
    }
    public String artist(){
        return artist;
    }
    public int bpm(){
        return bpm;
    }
    public String toString(){
        return title;
    }
}

class songV3 implements Comparable <songV3>{
    private String title;
    private String artist;
    private int bpm;

    public int compareTo(songV3 s){
        return title.compareTo(s.getTitle());
    }

    public songV3(String title, String artist, int bpm){
        this.title = title;
        this.artist = artist;
        this.bpm = bpm;
    }

    public String getTitle(){
        return title;
    }
    public String artist(){
        return artist;
    }
    public int bpm(){
        return bpm;
    }
    public String toString(){
        return title;
    }
}

class MockSong{

    public static  List<String> getSongString(){
         List<String> song = new ArrayList<>();
         song.add("mere bhole sambhu");
         song.add("tum hi ho");
         song.add("mere naal tu");
         song.add("aye mere watan ke");
         return song;
    }

    public static List<songV3> getSongV2(){
        List<songV3> song = new ArrayList<>();
        song.add(new songV3("tum hi ho ", "arjit", 100));
        song.add(new songV3("milo ho ", "rohan", 60));
        song.add(new songV3("maan jawo na ", "ramesh", 50));
        song.add(new songV3("lo maan liya ", "rahul", 90));
        return song;
    }
}

public class jukebox3UsingComparator{
    public static void main(String[] args) {
        new Jukebox2().go();
    }

    public void go(){
        List<songV3> songList = MockSong.getSongV2();
        System.out.println(songList);
        
        Collections.sort(songList);
        System.out.println(songList);

        ArtistCompare  artistCompare = new ArtistCompare();
        songList.sort(artistCompare);
        System.out.println(songList);
    }
}

class ArtistCompare implements Comparator <songV3>{
    public int compare(songV3 one, songV3 two){
        return one.artist().compareTo(two.artist());
    }
}



