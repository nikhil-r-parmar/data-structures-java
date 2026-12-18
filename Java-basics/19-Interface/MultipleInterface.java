
// Create two interfaces named Camera and MusicPlayer.
// Create a class named SmartPhone that implements both interfaces.

interface Camera {
    void takePhoto();
}

interface musicPlayer {
    void playMusic();
}

class SmartPhone implements Camera, musicPlayer {
    @Override
    public void takePhoto() {
        System.out.println("Photo Captured");      
    }

    @Override
    public void playMusic() {
        System.out.println("Music Playing");
    }

}

public class MultipleInterface {
    public static void main(String[] args) {
        SmartPhone phone = new SmartPhone();

        phone.takePhoto();
        phone.playMusic();
    }
}
