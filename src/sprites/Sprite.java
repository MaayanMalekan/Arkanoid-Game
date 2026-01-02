// 212332738 Maayan Malekan.

package sprites;
import biuoop.DrawSurface;
import game.Game;

/**
 * The sprites.Sprite interface represents objects that can be drawn on the screen and can change over time.
 */
public interface Sprite {

    /**
     * Draws the sprite on the given DrawSurface.
     *
     * @param d the DrawSurface on which the sprite should be drawn.
     */
    void drawOn(DrawSurface d);

    /**
     * Notifies the sprite that a time unit has passed.
     * The sprite should update its state accordingly.
     */
    void timePassed();

    /**
     * Adds the sprite to the given game.
     *
     * @param g the game to which the sprite should be added.
     */
    void addToGame(Game g);
}