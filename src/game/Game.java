// 212332738 Maayan Malekan.

package game;
import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.Sleeper;
import collections.GameEnvironment;
import collections.SpriteCollection;
import geometry.Point;
import geometry.Rectangle;
import geometry.Velocity;
import logic.BallRemover;
import logic.BlockRemover;
import logic.Collidable;
import logic.ScoreTrackingListener;
import sprites.Ball;
import sprites.Block;
import sprites.FrameBlock;
import sprites.Paddle;
import sprites.ScoreIndicator;
import sprites.Sprite;
import utils.Counter;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * The game.Game class manages the game environment and controls the game loop.
 * It initializes the game with sprites and collidables, and runs the game loop.
 */
public class Game {
    private SpriteCollection sprites;
    private GameEnvironment environment;
    private GUI gui;
    private final double width = 800;
    private final double height = 600;
    private List<Ball> balls;
    private Counter remainedBlocks;
    private Counter remainedBalls;
    private Counter score;

    /**
     * Constructs a game.Game object and initializes the sprite collection, game environment, and GUI.
     */
    public Game() {
        sprites = new SpriteCollection();
        environment = new GameEnvironment();
        gui = new GUI("Arkanoid", (int) width, (int) height);
        balls = new ArrayList<>();
        remainedBlocks = new Counter();
        remainedBalls = new Counter();
        score = new Counter();
    }

    /**
     * Adds a collidable object to the game environment.
     *
     * @param c the collidable object to be added
     */
    public void addCollidable(Collidable c) {
        environment.addCollidable(c);
    }

    /**
     * Adds a sprite object to the sprite collection.
     *
     * @param s the sprite object to be added
     */
    public void addSprite(Sprite s) {
        sprites.addSprite(s);
    }

    /**
     * Removes a collidable object from the game environment.
     *
     * @param c the collidable object to be removed
     */
    public void removeCollidable(Collidable c) {
        environment.removeCollidable(c);
    }

    /**
     * Removes a sprite object from the sprite collection.
     *
     * @param s the sprite object to be removed
     */
    public void removeSprite(Sprite s) {
        sprites.removeSprite(s);
    }

    /**
     * Retrieves the list of balls in the game.
     *
     * @return the list of balls in the game
     */
    public List<Ball> getBalls() {
        return balls;
    }

    /**
     * Initializes the game with a background, balls, paddle, frame blocks, and row blocks.
     */
    public void initialize() {
        Block background = new Block(new Point(0, 0), width, height, Color.WHITE);
        background.addToGame(this);
        balls.add(new Ball(new Point(180, 400), 5, Color.DARK_GRAY, environment));
        balls.add(new Ball(new Point(400, 200), 5, Color.DARK_GRAY, environment));
        balls.add(new Ball(new Point(400, 450), 5, Color.DARK_GRAY, environment));
        balls.get(0).setVelocity(Velocity.fromAngleAndSpeed(300, 5));
        balls.get(1).setVelocity(Velocity.fromAngleAndSpeed(200, 5));
        balls.get(2).setVelocity(Velocity.fromAngleAndSpeed(100, 5));
        remainedBalls.increase(balls.size());
        biuoop.KeyboardSensor keyboard = gui.getKeyboardSensor();
        double paddleWidth = 100;
        double paddleHeight = 25;
        Paddle paddle = new Paddle(keyboard, new Rectangle(new Point((width - paddleWidth) / 2,
                height - paddleHeight - 20), paddleWidth, paddleHeight), Color.BLACK, balls);
        paddle.addToGame(this);
        for (Ball ball : balls) {
            ball.addToGame(this);
        }
        Block frameUp = new FrameBlock(new Point(0, 25), width, 20, Color.GRAY);
        Block deathRegio = new FrameBlock(new Point(20, height - 1), width - 40, 1, Color.WHITE);
        Block frameLeft = new FrameBlock(new Point(0, 25), 20, height - 20, Color.GRAY);
        Block frameRight = new FrameBlock(new Point(width - 20, 25), 20, height - 20, Color.GRAY);
        frameUp.addToGame(this);
        deathRegio.addToGame(this);
        frameLeft.addToGame(this);
        frameRight.addToGame(this);
        ScoreIndicator scoreIndicator = new ScoreIndicator(score);
        scoreIndicator.addToGame(this);
        BallRemover ballRemover = new BallRemover(this, remainedBalls);
        deathRegio.addHitListener(ballRemover);
        initRow(12, 1, Color.PINK);
        initRow(11, 2, Color.MAGENTA);
        initRow(10, 3, Color.BLUE);
        initRow(9, 4, Color.GREEN);
        initRow(8, 5, Color.YELLOW);
        initRow(7, 6, Color.RED);
    }

    /**
     * Initializes a row of blocks with the specified number of blocks, row number, and color.
     *
     * @param numBlock the number of blocks in the row
     * @param numRow   the row number
     * @param color    the color of the blocks
     */
    private void initRow(int numBlock, int numRow, Color color) {
        BlockRemover blockRemover = new BlockRemover(this, remainedBlocks);
        ScoreTrackingListener scoreTrackingListener = new ScoreTrackingListener(score);
        double blockWidth = 50;
        double blockHeight = 30;
        for (int i = 1; i <= numBlock; i++) {
            Block block = new Block(new Point(width - blockWidth * i - 20, 75 + blockHeight * (numRow - 1)),
                    blockWidth, blockHeight, color);
            block.addToGame(this);
            block.addHitListener(blockRemover);
            block.addHitListener(scoreTrackingListener);
        }
        remainedBlocks.increase(numBlock);
    }

    /**
     * Runs the game loop, which continuously updates and draws all sprites.
     */
    public void run() {
        int framesPerSecond = 60;
        int millisecondsPerFrame = 1000 / framesPerSecond;
        while (true) {
            Sleeper sleeper = new Sleeper();
            long startTime = System.currentTimeMillis(); // timing
            DrawSurface d = gui.getDrawSurface();
            this.sprites.drawAllOn(d);
            gui.show(d);
            this.sprites.notifyAllTimePassed();
            long usedTime = System.currentTimeMillis() - startTime;
            long milliSecondLeftToSleep = millisecondsPerFrame - usedTime;
            if (milliSecondLeftToSleep > 0) {
                sleeper.sleepFor(milliSecondLeftToSleep);
            }
            if (remainedBlocks.getValue() == 0 || remainedBalls.getValue() == 0) {
                if (remainedBlocks.getValue() == 0) {
                    score.increase(100);
                }
                gui.close();
                return;
            }
        }
    }

    /**
     * The main method that creates and runs the game.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        Game game = new Game();
        game.initialize();
        game.run();
    }
}