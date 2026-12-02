package comandos;

import dispositivos.TV;

public class TVOnCommand implements Command {
    private final TV tv;
    private final int channel;
    private final int volume;

    public TVOnCommand(TV tv, int channel, int volume) {
        this.tv = tv;
        this.channel = channel;
        this.volume = volume;
    }

    @Override
    public void execute() {
        tv.on();
        tv.setInputChannel(channel);
        tv.setVolume(volume);
    }
}