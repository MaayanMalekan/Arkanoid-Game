// 212332738 Maayan Malekan.

package logic;
import game.Game;
import sprites.Ball;
import sprites.Block;
import utils.Counter;

/**
 * The logic.BallRemover class is in charge of removing balls from the game, and keeping count
 * of the number of balls that remain.
 */
public class BallRemover implements HitListener {
    private Game game;
    private Counter remainingBalls;

    /**
     * Constructs a logic.BallRemover.
     *
     * @param game the game from which balls will be removed
     * @param remainingBalls a counter for the remaining balls in the game
     */
    public BallRemover(Game game, Counter remainingBalls) {
        this.game = game;
        this.remainingBalls = remainingBalls;
    }

    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        hitter.removeFromGame(game);
        remainingBalls.decrease(1);
        game.getBalls().remove(hitter);
    }
}