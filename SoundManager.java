import javax.sound.sampled.*;
import java.io.*;
import java.util.HashMap;

public class SoundManager {

    HashMap<String, Clip> clips;

    private static SoundManager instance = null;

    private SoundManager() {
        clips = new HashMap<String, Clip>();

        clips.put("walk",       loadClip("walk.wav"));        // 5 sec walking loop
        clips.put("collide",    loadClip("collide.wav"));     // 1 sec collision hit
        clips.put("collect",    loadClip("collect.wav"));     // 1 sec collectable pickup
        clips.put("bgMusic",    loadClip("bgMusic.wav"));     // 2m35s background music
        clips.put("gameOver",   loadClip("gameOver.wav"));    // 8 sec game over music
    }

    public static SoundManager getInstance() {
        if (instance == null)
            instance = new SoundManager();
        return instance;
    }

    public Clip loadClip(String fileName) {
        AudioInputStream audioIn;
        Clip clip = null;
        try {
            File file = new File(fileName);
            audioIn = AudioSystem.getAudioInputStream(file.toURI().toURL());
            clip = AudioSystem.getClip();
            clip.open(audioIn);
        } catch (Exception e) {
            System.out.println("Error opening sound files: " + e);
        }
        return clip;
    }

    public Clip getClip(String title) {
        return clips.get(title);
    }

    public void playClip(String title, boolean looping) {
        Clip clip = getClip(title);
        if (clip != null) {
            clip.setFramePosition(0);
            if (looping)
                clip.loop(Clip.LOOP_CONTINUOUSLY);
            else
                clip.start();
        }
    }

    public void stopClip(String title) {
        Clip clip = getClip(title);
        if (clip != null) {
            clip.stop();
        }
    }

    public boolean isPlaying(String title) {
        Clip clip = getClip(title);
        return clip != null && clip.isRunning();
    }

    public void setVolume(String title, float volume) {
        Clip clip = getClip(title);
        if (clip != null) {
            FloatControl gainControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            // volume: 0.0f = silent, 1.0f = full volume
            // converts to decibels for the gain control
            float dB = (float) (Math.log(volume) / Math.log(10.0) * 20.0);
            gainControl.setValue(dB);
        }
    }
}