package comandos;

import dispositivos.SecurityControl;

public class SecurityControlArmCommand implements Command {
    private final SecurityControl securityControl;

    public SecurityControlArmCommand(SecurityControl securityControl) {
        this.securityControl = securityControl;
    }

    @Override
    public void execute() {
        securityControl.arm();
    }
}