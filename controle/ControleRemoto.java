package controle;

import comandos.Command;
import comandos.NoCommand;
import java.io.File;
import java.util.List;

public class ControleRemoto {
    private final Command[] slots;
    private final String arquivoBackup;

    public ControleRemoto(int totalSlots, String arquivoBackup) {
        this.slots = new Command[totalSlots];
        this.arquivoBackup = arquivoBackup;
        Command noCommand = new NoCommand();
        for (int i = 0; i < totalSlots; i++) {
            this.slots[i] = noCommand;
        }
    }

    public void setCommand(int slot, Command comando) {
        validarSlot(slot);
        slots[slot] = (comando != null) ? comando : new NoCommand();
    }

    public void pressionarBotao(int slot) {
        validarSlot(slot);
        Command comando = slots[slot];
        comando.execute();
        comando.store(arquivoBackup);
    }

    public void restaurarAposPane() {
        List<Command> historico = Command.load(arquivoBackup);
        if (historico.isEmpty()) {
            System.out.println("Nenhum comando encontrado no backup para restauracao.");
            return;
        }
        System.out.println("Restaurando " + historico.size() + " comando(s) na ordem original...");
        for (Command comando : historico) {
            comando.execute();
        }
    }

    public void limparBackup() {
        File file = new File(arquivoBackup);
        if (file.exists()) {
            file.delete();
        }
    }

    private void validarSlot(int slot) {
        if (slot < 0 || slot >= slots.length) {
            throw new IllegalArgumentException("Slot invalido: " + slot);
        }
    }
}