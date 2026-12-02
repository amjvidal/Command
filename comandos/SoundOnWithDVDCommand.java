package comandos;

import dispositivos.Sound;

public class SoundOnWithDVDCommand implements Command {
    private final Sound sound;
    private final int volume;

    public SoundOnWithDVDCommand(Sound sound, int volume) {
        this.sound = sound;
        this.volume = volume;
    }

    @Override
    public void execute() {
        sound.on();
        sound.setDvd();
        sound.setVolume(volume);
    }
}