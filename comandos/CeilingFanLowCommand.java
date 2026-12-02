package comandos;

import dispositivos.CeilingFan;

public class CeilingFanLowCommand implements Command {
    private final CeilingFan ceilingFan;

    public CeilingFanLowCommand(CeilingFan ceilingFan) {
        this.ceilingFan = ceilingFan;
    }

    @Override
    public void execute() {
        ceilingFan.low();
    }
}