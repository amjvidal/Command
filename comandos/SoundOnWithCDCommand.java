package comandos;

import dispositivos.Sound;

public class SoundOnWithCDCommand implements Command {
    private final Sound sound;
    private final int volume;

    public SoundOnWithCDCommand(Sound sound, int volume) {
        this.sound = sound;
        this.volume = volume;
    }

    @Override
    public void execute() {
        sound.on();
        sound.setCd();
        sound.setVolume(volume);
    }
}