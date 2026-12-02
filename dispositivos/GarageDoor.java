package dispositivos;

import java.io.Serializable;

public class GarageDoor implements Serializable {
    private static final long serialVersionUID = 1L;

    public void up() {
        System.out.println("Portao da garagem subindo.");
    }

    public void down() {
        System.out.println("Portao da garagem descendo.");
    }

    public void stop() {
        System.out.println("Portao da garagem parado.");
    }
}