package dispositivos;

import java.io.Serializable;

public class Light implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public void on() {
        System.out.println("Luz ligada.");
    }

    public void off() {
        System.out.println("Luz desligada.");
    }
}