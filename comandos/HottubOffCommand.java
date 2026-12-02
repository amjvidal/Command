package comandos;

import dispositivos.Hottub;

public class HottubOffCommand implements Command {
    private final Hottub hottub;

    public HottubOffCommand(Hottub hottub) {
        this.hottub = hottub;
    }

    @Override
    public void execute() {
        hottub.jetsOff();
    }
}