package de.oose.breakout.input;

import java.io.IOException;

public class TerminalInputSource implements InputSource {

    @Override
    public Command readCommand() {
        try {
            if (System.in.available() == 0) {
                return Command.NONE;
            }
            int ch = System.in.read();
            return switch (ch) {
                case 'a', 'A' -> Command.MOVE_LEFT;
                case 'd', 'D' -> Command.MOVE_RIGHT;
                case ' '      -> Command.LAUNCH;
                case 'q', 'Q' -> Command.QUIT;
                default       -> Command.NONE;
            };
        } catch (IOException e) {
            return Command.NONE;
        }
    }
}
