package comandos;

import dispositivos.Sound;

public class SoundOnWithRadioCommand implements Command {
    private final Sound sound;
    private final int volume;

    public SoundOnWithRadioCommand(Sound sound, int volume) {
        this.sound = sound;
        this.volume = volume;
    }

    @Override
    public void execute() {
        sound.on();
        sound.setRadio();
        sound.setVolume(volume);
    }
}