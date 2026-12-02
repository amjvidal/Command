package comandos;

public class NoCommand implements Command {
    private static final long serialVersionUID = 1L;

    @Override
    public void execute() {
        System.out.println("Botao sem comando configurado.");
    }

    @Override
    public void store(String arquivo) {
        // nao persiste comandos vazios no historico de backup
    }
}