package comandos;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public interface Command extends Serializable {

    void execute();

    default void store(String arquivo) {
        List<Command> historico = load(arquivo);
        historico.add(this);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivo))) {
            oos.writeObject(historico);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao salvar comando no disco: " + e.getMessage(), e);
        }
    }

    @SuppressWarnings("unchecked")
    static List<Command> load(String arquivo) {
        File file = new File(arquivo);
        if (!file.exists() || file.length() == 0) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Command>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Erro ao carregar comandos do disco: " + e.getMessage(), e);
        }
    }
}