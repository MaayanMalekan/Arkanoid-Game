//212332738 Maayan Malekan.

package logic;
import sprites.Ball;
import sprites.Block;

/**
 * An interface for objects that should be notified of hit events.
 */
public interface HitListener {

    /**
     * This method is called whenever the {@code beingHit} object is hit.
     * The {@code hitter} parameter is the sprites.Ball that's doing the hitting.
     *
     * @param beingHit the sprites.Block that is being hit
     * @param hitter the sprites.Ball that is hitting the sprites.Block
     */
    void hitEvent(Block beingHit, Ball hitter);
}