// 212332738 Maayan Malekan.

package logic;
import sprites.Ball;
import sprites.Block;
import utils.Counter;

/**
 * The logic.ScoreTrackingListener class tracks score increments when blocks are hit by balls.
 */
public class ScoreTrackingListener implements HitListener {
    private Counter currentScore;

    /**
     * Constructs a logic.ScoreTrackingListener with the given score counter.
     *
     * @param scoreCounter the counter for tracking the score
     */
    public ScoreTrackingListener(Counter scoreCounter) {
        this.currentScore = scoreCounter;
    }

    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        currentScore.increase(5);
    }
}