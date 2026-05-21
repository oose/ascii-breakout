package de.oose.breakout.input;

/**
 * Source of player input commands, abstracted from the physical input device.
 */
public interface InputSource {

    /**
     * Player actions that can be issued during a game tick.
     */
    enum Command {
        /** Move the paddle one column to the left. */
        MOVE_LEFT,
        /** Move the paddle one column to the right. */
        MOVE_RIGHT,
        /** Launch the ball from the paddle. */
        LAUNCH,
        /** Immediately exit the game. */
        QUIT,
        /** No input is available this tick. */
        NONE
    }

    /**
     * Returns the next pending command without blocking.
     *
     * @return the next command, or {@link Command#NONE} if no input is waiting
     */
    Command readCommand();
}
