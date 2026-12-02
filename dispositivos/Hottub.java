package dispositivos;

import java.io.Serializable;

public class Hottub implements Serializable {
    private static final long serialVersionUID = 1L;

    private int temperature;

    public void circulate() {
        System.out.println("Banheira (Hottub) circulando agua.");
    }

    public void jetsOn() {
        System.out.println("Jatos da banheira ligados.");
    }

    public void jetsOff() {
        System.out.println("Jatos da banheira desligados.");
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
        System.out.println("Temperatura da banheira ajustada para " + this.temperature + "°C.");
    }
}