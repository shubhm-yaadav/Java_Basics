// Create two interfaces: Camera and MusicPlayer. Camera should contain takePhoto() and MusicPlayer should contain playMusic(). Create a SmartPhone class that implements both interfaces. Create a SmartPhone object and store its reference in both interface types. Call the respective methods. Explain how interfaces allow a class to implement multiple types.


interface Camera{

    public void takePhoto();
}

interface MusicPlayer{

    public void PlayMusic();
}

class Smartphone implements Camera , MusicPlayer{

    public void takePhoto(){
        System.out.println("The photo is taken ");
    }

    public void PlayMusic(){
        System.out.println("The music is started playing");
    }
}
public class interfaceImplement {
    public static void main(String[] args) {

        Smartphone smartphone = new Smartphone();
        Camera m = smartphone;
        m.takePhoto();
        
        MusicPlayer c = smartphone;
        c.PlayMusic();

       

    }
}
