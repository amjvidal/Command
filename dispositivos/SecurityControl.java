package dispositivos;

import java.io.Serializable;

public class SecurityControl implements Serializable {
    private static final long serialVersionUID = 1L;

    public void arm() {
        System.out.println("Sistema de seguranca ARMADO.");
    }

    public void disarm() {
        System.out.println("Sistema de seguranca DESARMADO.");
    }
}