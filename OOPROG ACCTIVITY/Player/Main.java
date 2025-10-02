package mp3;

public class Main {
    public static void main(String[] args) {
        System.out.println("Action: Invoking playAudio() and playVideo() methods for MP3Player created with MP3Player().");
        MediaPlayer mp3 = new MP3Player();
        mp3.playAudio();
        mp3.playVideo();

        System.out.println();

        System.out.println("Action: Invoking playAudio() and playVideo() methods for MP4Player created with MP4Player().");
        MediaPlayer mp4 = new MP4Player();
        mp4.playAudio();
        mp4.playVideo();

        System.out.println();

        System.out.println("Action: Invoking playAudio() and playVideo() methods for Device created with Device(MP3Player) and Device(MP4Player).");
        Device device1 = new Device(new MP3Player());
        device1.playAudio();
        device1.playVideo();

        Device device2 = new Device(new MP4Player());
        device2.playAudio();
        device2.playVideo();
    }
}