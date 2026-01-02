// 212332738 Maayan Malekan.

package sprites;
import biuoop.DrawSurface;
import collections.GameEnvironment;
import game.Game;
import geometry.Line;
import geometry.Point;
import geometry.Velocity;
import logic.CollisionInfo;
import java.awt.Color;

/**
 * The sprites.The Ball class represents a ball with a center point, radius, color, velocity,
 * and a frame within which it moves.
 */
public class Ball implements Sprite {
    private Point center;
    private int radius;
    private java.awt.Color color;
    private Velocity velocity;
    private GameEnvironment gameEnvironment;

    /**
     * Constructs a sprites.Ball object with a specified center point, radius, color,
     * and game environment.
     *
     * @param center the center point of the ball
     * @param radius the radius of the ball
     * @param color  the color of the ball
     * @param gameEnvironment the game environment in which the ball moves
     */
    public Ball(Point center, int radius, Color color, GameEnvironment gameEnvironment) {
        this.center = center;
        this.radius = radius;
        this.color = color;
        this.gameEnvironment = gameEnvironment;
    }

    /**
     * Copy constructor for creating a new sprites.Ball object that is a copy of an existing sprites.Ball object.
     *
     * @param other the sprites.Ball object to copy
     */
    public Ball(Ball other) {
        this.center = other.center;
        this.radius = other.radius;
        this.color = other.color;
        this.velocity = other.velocity;
        this.gameEnvironment = other.gameEnvironment;
    }

    /**
     * Gets the center point of the ball.
     *
     * @return the center point of the ball
     */
    public Point getCenter() {
        return center;
    }

    /**
     * Gets the x-coordinate of the ball's center.
     *
     * @return the x-coordinate of the center
     */
    public int getX() {
        return (int) Math.round(center.getX());
    }

    /**
     * Gets the y-coordinate of the ball's center.
     *
     * @return the y-coordinate of the center
     */
    public int getY() {
        return (int) Math.round(center.getY());
    }

    /**
     * Gets the radius of the ball.
     *
     * @return the radius of the ball
     */
    public int getRadius() {
        return radius;
    }

    /**
     * Gets the color of the ball.
     *
     * @return the color of the ball
     */
    public Color getColor() {
        return color;
    }

    /**
     * Sets the color of the object.
     *
     * @param color the new color to set
     */
    public void setColor(Color color) {
        this.color = color;
    }

    /**
     * Sets the velocity of the ball.
     *
     * @param v the geometry.Velocity object representing the new velocity
     */
    public void setVelocity(Velocity v) {
        velocity = new Velocity(v);
    }

    /**
     * Sets the velocity of the ball.
     *
     * @param dx the change in x per time unit
     * @param dy the change in y per time unit
     */
    public void setVelocity(double dx, double dy) {
        velocity = new Velocity(dx, dy);
    }

    /**
     * Gets the velocity of the ball.
     *
     * @return the geometry.Velocity object representing the ball's velocity
     */
    public Velocity getVelocity() {
        if (velocity == null) {
            return new Velocity(0, 0);
        }
        return velocity;
    }

    /**
     * Moves the ball one step forward, handling collisions with the environment.
     */
    public void moveOneStep() {
        Line trajectory = new Line(center.getX(), center.getY(), center.getX() + velocity.getDx(),
                center.getY() + velocity.getDy());
        // Find the closest collision point along the trajectory within the game environment
        CollisionInfo collInfo = gameEnvironment.getClosestCollision(trajectory);
        // If no collision is detected, move the ball to its new position based on its velocity
        if (collInfo == null) {
            center = this.getVelocity().applyToPoint(this.center);
            return;
        }
        changeCenter(collInfo);
        // Update the ball's velocity based on the collision response
        setVelocity(collInfo.collisionObject().hit(this, collInfo.collisionPoint(), velocity));
    }

    /**
     * Adjusts the ball's center after a collision to ensure it doesn't get stuck.
     *
     * @param collInfo the information about the collision
     */
    private void changeCenter(CollisionInfo collInfo) {
        Line collLine = new Line(center, collInfo.collisionPoint());
        // Check if the collision occurred on the top or bottom edge of the collision object
        if (collLine.isIntersecting(collInfo.collisionObject().getCollisionRectangle().getEdges()[0])
                || collLine.isIntersecting(collInfo.collisionObject().getCollisionRectangle().getEdges()[1])) {
            // If the ball is coming from above, set its center just above the collision point
            if (center.getY() < collInfo.collisionPoint().getY()) {
                center.setY(collInfo.collisionPoint().getY() - 1);
            } else { // If the ball is coming from below, set its center just below the collision point
                center.setY(collInfo.collisionPoint().getY() + 1);
            }
        }
        // Check if the collision occurred on the left or right edge of the collision object
        if (collLine.isIntersecting(collInfo.collisionObject().getCollisionRectangle().getEdges()[2])
                || collLine.isIntersecting(collInfo.collisionObject().getCollisionRectangle().getEdges()[3])) {
            // If the ball is coming from the left, set its center just left of the collision point
            if (center.getX() < collInfo.collisionPoint().getX()) {
                center.setX(collInfo.collisionPoint().getX() - 1);
            } else { // If the ball is coming from the right, set its center just right of the collision point
                center.setX(collInfo.collisionPoint().getX() + 1);
            }
        }
    }

    /**
     * Notifies the ball that time has passed, moving it one step.
     */
    public void timePassed() {
        moveOneStep();
    }

    /**
     * Draws the ball on the specified drawing surface.
     *
     * @param surface the DrawSurface object to draw the ball on
     */
    public void drawOn(DrawSurface surface) {
        surface.setColor(Color.BLACK);
        surface.drawCircle((int) Math.round(center.getX()), (int) Math.round(center.getY()), radius);
        surface.setColor(color);
        surface.fillCircle((int) Math.round(center.getX()), (int) Math.round(center.getY()), radius);
    }

    /**
     * Adds the ball to the specified game.
     *
     * @param g the game to which the ball should be added
     */
    public void addToGame(Game g) {
        g.addSprite(this);
    }

    /**
     * Removes this sprite from the specified game.
     *
     * @param g the game from which this sprite will be removed
     */
    public void  removeFromGame(Game g) {
        g.removeSprite(this);
    }
}