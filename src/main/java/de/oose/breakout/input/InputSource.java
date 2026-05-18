package de.oose.breakout.input;

public interface InputSource {

    enum Command {
        MOVE_LEFT,
        MOVE_RIGHT,
        LAUNCH,
        QUIT,
        NONE
    }

    Command readCommand();
}
