package comandos;

import java.io.EOFException;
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
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivo, true))) {
            oos.writeObject(this);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao salvar comando no disco: " + e.getMessage(), e);
        }
    }

    static List<Command> load(String arquivo) {
        List<Command> comandos = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
            while (true) {
                comandos.add((Command) ois.readObject());
            }
        } catch (EOFException e) {
            // Fim esperado da leitura do arquivo
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Erro ao carregar comandos do disco: " + e.getMessage(), e);
        }
        return comandos;
    }
}