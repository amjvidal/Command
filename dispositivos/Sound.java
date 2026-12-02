package dispositivos;

import java.io.Serializable;

public class Sound implements Serializable {
    private static final long serialVersionUID = 1L;
    private int volume;

    public void on() {
        System.out.println("Som ligado.");
    }

    public void off() {
        System.out.println("Som desligado.");
    }

    public void setCd() {
        System.out.println("Som configurado para entrada CD.");
    }

    public void setDvd() {
        System.out.println("Som configurado para entrada DVD.");
    }

    public void setRadio() {
        System.out.println("Som configurado para modo Radio.");
    }

    public void setVolume(int volume) {
        this.volume = volume;
        System.out.println("Volume do som ajustado para " + this.volume + ".");
    }
}