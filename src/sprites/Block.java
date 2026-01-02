// 212332738 Maayan Malekan.

package sprites;
import biuoop.DrawSurface;
import game.Game;
import geometry.Point;
import geometry.Rectangle;
import geometry.Velocity;
import logic.Collidable;
import logic.HitListener;
import logic.HitNotifier;
import java.awt.Color;
import java.util.List;
import java.util.ArrayList;

/**
 * The sprites.Block class represents a block in the game that can collide with a ball and be drawn on the screen.
 */
public class Block implements Collidable, Sprite, HitNotifier {
    private Rectangle collisionRectangle;
    private java.awt.Color color;
    private final double epsilon = 0.000001d;
    private List<HitListener> hitListeners;

    /**
     * Constructs a sprites.Block with a specified collision rectangle and color.
     *
     * @param collisionRectangle the rectangle representing the block's collision area
     * @param color              the color of the block
     */
    public Block(Rectangle collisionRectangle, java.awt.Color color) {
        this.collisionRectangle = new Rectangle(collisionRectangle);
        this.color = color;
        this.hitListeners = new ArrayList<>();
    }

    /**
     * Constructs a sprites.Block with a specified upper-left point, width, height, and color.
     *
     * @param upperLeft the upper-left point of the block's collision rectangle
     * @param width     the width of the block's collision rectangle
     * @param height    the height of the block's collision rectangle
     * @param color     the color of the block
     */
    public Block(Point upperLeft, double width, double height, java.awt.Color color) {
        this.collisionRectangle = new Rectangle(upperLeft, width, height);
        this.color = color;
        this.hitListeners = new ArrayList<>();
    }

    /**
     * Returns the collision rectangle of the block.
     *
     * @return the collision rectangle
     */
    public Rectangle getCollisionRectangle() {
        return this.collisionRectangle;
    }

    /**
     * Handles the collision with the block by updating the ball's velocity based on the collision point.
     * If the collision occurs at the block's edges, it reflects the ball's velocity.
     * Additionally, if the ball's color does not match the block's color, it notifies listeners of the hit event.
     *
     * @param hitter          the ball hitting the block
     * @param collisionPoint  the point of collision
     * @param currentVelocity the current velocity of the ball
     * @return the new velocity of the ball after the collision
     */
    public Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity) {
        Velocity vel = new Velocity(currentVelocity);
        // Check if collision occurred at the top or bottom edge
        if (Math.abs(collisionPoint.getY() - collisionRectangle.getUpperLeft().getY()) <= epsilon
                || Math.abs(collisionPoint.getY() - collisionRectangle.getUpperLeft().getY()
                - collisionRectangle.getHeight()) <= epsilon) {
            vel.setDy(-currentVelocity.getDy());
        }
        // Check if collision occurred at the left or right edge
        if (Math.abs(collisionPoint.getX() - collisionRectangle.getUpperLeft().getX()) <= epsilon
                || Math.abs(collisionPoint.getX() - collisionRectangle.getUpperLeft().getX()
                - collisionRectangle.getWidth()) <= epsilon) {
            vel.setDx(-currentVelocity.getDx());
        }
        if (!ballColorMatch(hitter)) {
            this.notifyHit(hitter);
        }
        return vel;
    }

    /**
     * Draws the block on the given drawing surface.
     *
     * @param surface the drawing surface
     */
    public void drawOn(DrawSurface surface) {
        int x = (int) Math.round(collisionRectangle.getUpperLeft().getX());
        int y = (int) Math.round(collisionRectangle.getUpperLeft().getY());
        surface.setColor(Color.BLACK);
        surface.drawRectangle(x, y, (int) collisionRectangle.getWidth(), (int) collisionRectangle.getHeight());
        surface.setColor(color);
        surface.fillRectangle(x, y, (int) collisionRectangle.getWidth(), (int) collisionRectangle.getHeight());
    }

    /**
     * Notifies the block that time has passed. Currently, this method does nothing.
     */
    public void timePassed() {
    }

    /**
     * Adds the block to the game by registering it as both a sprites.Sprite and a logic.Collidable.
     *
     * @param g the game to add the block to
     */
    public void addToGame(Game g) {
        g.addSprite(this);
        g.addCollidable(this);
    }

    /**
     * Checks if the color of the ball matches the color of the block.
     *
     * @param ball the ball to check against the block's color
     * @return true if the ball's color matches the block's color, false otherwise
     */
    public boolean ballColorMatch(Ball ball) {
        return color.equals(ball.getColor());
    }

    /**
     * Removes the block from the game by unregistering it as both a sprites.Sprite and a logic.Collidable.
     *
     * @param game the game to remove the block from
     */
    public void removeFromGame(Game game) {
        game.removeSprite(this);
        game.removeCollidable(this);
    }

    @Override
    public void addHitListener(HitListener hl) {
        hitListeners.add(hl);
    }

    @Override
    public void removeHitListener(HitListener hl) {
        hitListeners.remove(hl);
    }

    /**
     * Notifies all registered hit listeners about a hit event.
     *
     * @param hitter the ball that hit the block
     */
    private void notifyHit(Ball hitter) {
        // Make a copy of the hitListeners before iterating over them.
        List<HitListener> listeners = new ArrayList<HitListener>(this.hitListeners);
        // Notify all listeners about a hit event:
        for (HitListener hl : listeners) {
            hl.hitEvent(this, hitter);
        }
    }

    /**
     * Returns the color of the block.
     *
     * @return the color of the block
     */
    public java.awt.Color getColor() {
        return color;
    }
}