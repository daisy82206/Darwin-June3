package main;

import java.net.URL;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl; // ✨ IDINAGDAG PARA SA VOLUME!

public class Sound {
    
    Clip clip;
    URL soundURL[] = new URL[30];

    public Sound() {
        soundURL[0] = getClass().getResource("/sound/Seaside.wav");
        soundURL[1] = getClass().getResource("/sound/coin.wav");
        soundURL[2] = getClass().getResource("/sound/jump.wav");
    }

    public void setFile(int i) {
        try {
            if (soundURL[i] != null) {
                AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[i]);
                clip = AudioSystem.getClip();
                clip.open(ais);
            } else {
                System.out.println("⚠️ Babala: Walang nahanap na audio file sa index " + i + ". Tiyaking may .wav file sa folder.");
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void play() {
        if (clip != null) {
            clip.start();
        }
    }

    public void loop() {
        if (clip != null) {
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        }
    }

    public void stop() {
        if (clip != null) {
            clip.stop();
            clip.flush();
        }
    }

    // ==========================================
    // ✨ BAGONG METHOD: VOLUME CONTROL!
    // ==========================================
    public void setVolume(float volume) {
        try {
            if (clip != null && clip.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
                FloatControl gainControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
                // Tinatanggap nito ay decibels (dB). 
                // Negative = mas mahina. Positive = mas malakas.
                gainControl.setValue(volume); 
            }
        } catch (Exception e) {
            System.out.println("⚠️ Babala: Hindi suportado ang volume control sa audio format na ito.");
        }
    }
}