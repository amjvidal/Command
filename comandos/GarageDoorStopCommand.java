package comandos;

import dispositivos.GarageDoor;

public class GarageDoorStopCommand implements Command {
    private final GarageDoor garageDoor;

    public GarageDoorStopCommand(GarageDoor garageDoor) {
        this.garageDoor = garageDoor;
    }

    @Override
    public void execute() {
        garageDoor.stop();
    }
}