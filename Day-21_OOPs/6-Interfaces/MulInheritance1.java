public class MulInheritance1 {
    public static void main(String[] args) {
        Smartphone s1 = new Smartphone();
        s1.takePhoto();
        s1.playMusic();
    }
}

interface Camera{
    void takePhoto();
}

interface MusicPlayer{
    void playMusic();
}

//multiple inheretence
class Smartphone implements Camera, MusicPlayer{

    public void takePhoto(){
        System.out.println("Photo clicked");
    }

     public void playMusic(){
        System.out.println("Music play");
    }
    
}