package comandos;

import dispositivos.CeilingFan;

public class CeilingFanMediumCommand implements Command {
    private final CeilingFan ceilingFan;

    public CeilingFanMediumCommand(CeilingFan ceilingFan) {
        this.ceilingFan = ceilingFan;
    }

    @Override
    public void execute() {
        ceilingFan.medium();
    }
}