package comandos;

import dispositivos.Hottub;

public class HottubOnCommand implements Command {
    private final Hottub hottub;
    private final int temperature;

    public HottubOnCommand(Hottub hottub, int temperature) {
        this.hottub = hottub;
        this.temperature = temperature;
    }

    @Override
    public void execute() {
        hottub.setTemperature(temperature);
        hottub.circulate();
        hottub.jetsOn();
    }
}