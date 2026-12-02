package controle;

import comandos.Command;
import java.util.List;

public class ControleRemoto {
    private final Command[] slots;
    private final String arquivoBackup;

    public ControleRemoto(int totalSlots, String arquivoBackup) {
        this.slots = new Command[totalSlots];
        this.arquivoBackup = arquivoBackup;
    }

    public void setCommand(int slot, Command comando) {
        slots[slot] = comando;
    }

    public void pressionarBotao(int slot) {
        Command comando = slots[slot];
        comando.execute();
        comando.store(arquivoBackup);
    }

    public void restaurarAposPane() {
        List<Command> historico = Command.load(arquivoBackup);
        for (Command comando : historico) {
            comando.execute();
        }
    }
}