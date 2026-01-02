// 212332738 Maayan Malekan.

package sprites;
import biuoop.DrawSurface;
import biuoop.KeyboardSensor;
import game.Game;
import geometry.Point;
import geometry.Rectangle;
import geometry.Velocity;
import logic.Collidable;
import java.awt.Color;
import java.util.List;

/**
 * The sprites.Paddle class represents the paddle in the game, which is a moving rectangle
 * controlled by the keyboard to interact with the ball.
 */
public class Paddle implements Sprite, Collidable {
    private biuoop.KeyboardSensor keyboard;
    private Rectangle collisionRectangle;
    private Color color;
    private List<Ball> balls;

    /**
     * Constructs a sprites.Paddle with the given keyboard sensor, collision rectangle, color, and balls array.
     *
     * @param keyboard          the keyboard sensor
     * @param collisionRectangle the rectangle representing the paddle
     * @param color             the color of the paddle
     * @param balls             the array of balls in the game
     */
    public Paddle(biuoop.KeyboardSensor keyboard, Rectangle collisionRectangle, Color color, List<Ball> balls) {
        this.keyboard = keyboard;
        this.collisionRectangle = new Rectangle(collisionRectangle);
        this.color = color;
        this.balls = balls;
    }

    /**
     * Moves the paddle to the left.
     */
    public void moveLeft() {
        collisionRectangle = new Rectangle(new Point(collisionRectangle.getUpperLeft().getX() - 5,
                collisionRectangle.getUpperLeft().getY()), collisionRectangle.getWidth(),
                collisionRectangle.getHeight());
        // If the paddle goes off the left side of the screen, wrap it to the right side
        if (collisionRectangle.getUpperLeft().getX() + collisionRectangle.getWidth() <= 20) {
            collisionRectangle.getUpperLeft().setX(800 - 20);
        }
    }

    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        collisionRectangle = new Rectangle(new Point(collisionRectangle.getUpperLeft().getX() + 5,
                collisionRectangle.getUpperLeft().getY()), collisionRectangle.getWidth(),
                collisionRectangle.getHeight());
        // If the paddle goes off the right side of the screen, wrap it to the left side
        if (collisionRectangle.getUpperLeft().getX() >= 780) {
            collisionRectangle.getUpperLeft().setX(20 - collisionRectangle.getWidth());
        }
    }

    /**
     * Handles the passing of time and checks for keyboard inputs to move the paddle.
     */
    public void timePassed() {
        if (keyboard.isPressed(KeyboardSensor.LEFT_KEY)) {
            for (Ball ball : balls) {
                if (collisionRectangle.getUpperLeft().getX() - ball.getX() <= 5
                        && ball.getY() >= collisionRectangle.getUpperLeft().getY()) {
                    return;
                }
            }
            moveLeft();
        }
        if (keyboard.isPressed(KeyboardSensor.RIGHT_KEY)) {
            for (Ball ball : balls) {
                if (collisionRectangle.getUpperLeft().getX() + collisionRectangle.getWidth() - ball.getX() <= 5
                        && ball.getY() >= collisionRectangle.getUpperLeft().getY()) {
                    return;
                }
            }
            moveRight();
        }
    }

    /**
     * Draws the paddle on the given DrawSurface.
     *
     * @param d the DrawSurface to draw the paddle on
     */
    public void drawOn(DrawSurface d) {
        d.setColor(color);
        int x = (int) Math.round(collisionRectangle.getUpperLeft().getX());
        int y = (int) Math.round(collisionRectangle.getUpperLeft().getY());
        d.fillRectangle(x, y, (int) collisionRectangle.getWidth(), (int) collisionRectangle.getHeight());
    }

    /**
     * Returns the collision rectangle of the paddle.
     *
     * @return the collision rectangle of the paddle
     */
    public Rectangle getCollisionRectangle() {
        return collisionRectangle;
    }

    /**
     * Handles the collision of the paddle with a ball, calculating the new velocity after the hit.
     *
     * @param hitter          the ball hitting the paddle
     * @param collisionPoint the point of collision
     * @param currentVelocity the current velocity of the ball
     * @return the new velocity after the collision
     */
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        // Calculate the current speed of the ball
        double speed = Math.sqrt(Math.pow(currentVelocity.getDx(), 2) + Math.pow(currentVelocity.getDy(), 2));
        // Determine the impact location on the paddle and adjust the velocity accordingly
        switch (impactLocation(collisionPoint)) {
            case 1:
                return Velocity.fromAngleAndSpeed(210, speed);
            case 2:
                return Velocity.fromAngleAndSpeed(240, speed);
            case 3:
                return new Velocity(currentVelocity.getDx(), -currentVelocity.getDy());
            case 4:
                return Velocity.fromAngleAndSpeed(300, speed);
            case 5:
                return Velocity.fromAngleAndSpeed(330, speed);
            default:
                return new Velocity(-currentVelocity.getDx(), currentVelocity.getDy());
        }
    }

    /**
     * Determines the impact location on the paddle and returns the corresponding zone number.
     *
     * @param collisionPoint the point of collision
     * @return the zone number of the impact location
     */
    private int impactLocation(Point collisionPoint) {
        if (collisionPoint.getX() <= collisionRectangle.getUpperLeft().getX() + (collisionRectangle.getWidth() / 5)) {
            return 1;
        }
        if (collisionPoint.getX() <= collisionRectangle.getUpperLeft().getX()
                + (collisionRectangle.getWidth() / 5) * 2) {
            return 2;
        }
        if (collisionPoint.getX() <= collisionRectangle.getUpperLeft().getX()
                + (collisionRectangle.getWidth() / 5) * 3) {
            return 3;
        }
        if (collisionPoint.getX() <= collisionRectangle.getUpperLeft().getX()
                + (collisionRectangle.getWidth() / 5) * 4) {
            return 4;
        }
        if (collisionPoint.getX() <= collisionRectangle.getUpperLeft().getX() + collisionRectangle.getWidth()) {
            return 5;
        }
        return 0;
    }

    /**
     * Adds the paddle to the game as a collidable and a sprite.
     *
     * @param g the game to add the paddle to
     */
    public void addToGame(Game g) {
        g.addCollidable(this);
        g.addSprite(this);
    }
}