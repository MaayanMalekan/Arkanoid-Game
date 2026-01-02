// 212332738 Maayan Malekan.

package sprites;
import biuoop.DrawSurface;
import game.Game;
import utils.Counter;
import java.awt.Color;

/**
 * The sprites.ScoreIndicator class represents a sprite that displays the current score on the screen.
 */
public class ScoreIndicator implements Sprite {
    private Counter currentScore;

    /**
     * Constructs a sprites.ScoreIndicator with the given current score counter.
     *
     * @param currentScore the counter representing the current score
     */
    public ScoreIndicator(Counter currentScore) {
        this.currentScore = currentScore;
    }

    @Override
    public void drawOn(DrawSurface d) {
        d.setColor(Color.BLACK);
        d.drawText(350, 20, String.format("Score: %d", currentScore.getValue()), 15);
    }

    @Override
    public void timePassed() {
    }

    @Override
    public void addToGame(Game g) {
        g.addSprite(this);
    }
}