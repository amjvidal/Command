package dispositivos;

import java.io.Serializable;

public class TV implements Serializable {
    private static final long serialVersionUID = 1L;

    private int channel;
    private int volume;

    public void on() {
        System.out.println("TV ligada.");
    }

    public void off() {
        System.out.println("TV desligada.");
    }

    public void setInputChannel(int channel) {
        this.channel = channel;
        System.out.println("TV configurada para o canal " + this.channel + ".");
    }

    public void setVolume(int volume) {
        this.volume = volume;
        System.out.println("Volume da TV ajustado para " + this.volume + ".");
    }
}