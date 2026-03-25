package edu.hitsz.music;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import javax.sound.sampled.*;

public class MusicThread extends Thread {

    private String filename;
    private AudioFormat audioFormat;
    private byte[] samples;
    private boolean loop;
    private volatile boolean stop;

    private float volume = 1.0f;

    public MusicThread(String filename, boolean loop) {
        this.filename = filename;
        this.loop = loop;
        this.stop = false;
        reverseMusic();
    }

    public MusicThread(String filename, boolean loop, float volume) {
        this.filename = filename;
        this.loop = loop;
        this.stop = false;
        this.volume = volume;
        reverseMusic();
    }

    public void setVolume(float volume) {
        this.volume = Math.max(0f, Math.min(volume, 2.0f)); // 限制范围
    }

    public void stopMusic() {
        stop = true;
        this.interrupt();
    }

    public void reverseMusic() {
        try {
            AudioInputStream stream = AudioSystem.getAudioInputStream(new File(filename));
            audioFormat = stream.getFormat();
            samples = getSamples(stream);
        } catch (UnsupportedAudioFileException | IOException e) {
            e.printStackTrace();
        }
    }

    public byte[] getSamples(AudioInputStream stream) {
        int size = (int) (stream.getFrameLength() * audioFormat.getFrameSize());
        byte[] samples = new byte[size];
        try (DataInputStream dataInputStream = new DataInputStream(stream)) {
            dataInputStream.readFully(samples);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return samples;
    }

    public void play(InputStream source) {
        int size = (int) (audioFormat.getFrameSize() * audioFormat.getSampleRate());
        byte[] buffer = new byte[size];

        SourceDataLine dataLine = null;
        DataLine.Info info = new DataLine.Info(SourceDataLine.class, audioFormat);
        try {
            dataLine = (SourceDataLine) AudioSystem.getLine(info);
            dataLine.open(audioFormat, size);
        } catch (LineUnavailableException e) {
            e.printStackTrace();
        }

        dataLine.start();

        try {
            int numBytesRead = 0;
            while (numBytesRead != -1 && !stop && !Thread.currentThread().isInterrupted()) {
                numBytesRead = source.read(buffer, 0, buffer.length);
                if (numBytesRead != -1) {

                    // 🎚 调整音量：仅对16位PCM数据进行缩放
                    if (audioFormat.getSampleSizeInBits() == 16) {
                        for (int i = 0; i < numBytesRead; i += 2) {
                            int low = buffer[i] & 0xff;
                            int high = buffer[i + 1];
                            int sample = (high << 8) | low;
                            sample = (int) (sample * volume); // 应用音量缩放
                            buffer[i] = (byte) sample;
                            buffer[i + 1] = (byte) (sample >> 8);
                        }
                    }

                    dataLine.write(buffer, 0, numBytesRead);
                }
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }

        dataLine.drain();
        dataLine.close();
    }

    @Override
    public void run() {
        do {
            if (stop) break;
            InputStream stream = new ByteArrayInputStream(samples);
            play(stream);

            if (loop && !stop) {
                try {
                    Thread.sleep(500); // 循环播放间隔
                } catch (InterruptedException e) {
                    break;
                }
            }
        } while (loop && !stop && !Thread.currentThread().isInterrupted());
    }
}
