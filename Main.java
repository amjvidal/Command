import comandos.*;
import controle.ControleRemoto;
import dispositivos.*;

public class Main {
    public static void main(String[] args) {
        String arquivoBackup = "backup_comandos.dat";

        Light light = new Light();
        TV tv = new TV();
        Sound sound = new Sound();
        CeilingFan ceilingFan = new CeilingFan();
        GarageDoor garageDoor = new GarageDoor();
        Hottub hottub = new Hottub();
        SecurityControl securityControl = new SecurityControl();

        ControleRemoto controle = new ControleRemoto(10, arquivoBackup);
        controle.limparBackup();

        controle.setCommand(0, new LightOnCommand(light));
        controle.setCommand(1, new TVOnCommand(tv, 5, 18));
        controle.setCommand(2, new SoundOnWithCDCommand(sound, 12));
        controle.setCommand(3, new CeilingFanHighCommand(ceilingFan));
        controle.setCommand(4, new GarageDoorDownCommand(garageDoor));
        controle.setCommand(5, new HottubOnCommand(hottub, 38));
        controle.setCommand(6, new SecurityControlArmCommand(securityControl));
        controle.setCommand(7, new CeilingFanMediumCommand(ceilingFan));

        System.out.println("=== OPERACAO NORMAL (EXECUTANDO E SALVANDO COM STORE) ===");
        controle.pressionarBotao(0);
        controle.pressionarBotao(1);
        controle.pressionarBotao(2);
        controle.pressionarBotao(3);
        controle.pressionarBotao(4);
        controle.pressionarBotao(5);
        controle.pressionarBotao(6);
        controle.pressionarBotao(7);
        controle.pressionarBotao(9); 

        System.out.println("\n=== PANE ELETRICA! TODOS OS DISPOSITIVOS E CONTROLE REINICIADOS ===\n");
        controle = null;

        System.out.println("=== RESTAURACAO APOS PANE (CARREGANDO COM LOAD) ===");
        ControleRemoto controleRecuperado = new ControleRemoto(10, arquivoBackup);
        controleRecuperado.restaurarAposPane();
    }
}