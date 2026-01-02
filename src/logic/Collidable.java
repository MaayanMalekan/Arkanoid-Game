// 212332738 Maayan Malekan.

package logic;
import geometry.Point;
import geometry.Rectangle;
import geometry.Velocity;
import sprites.Ball;

/**
 * The logic.Collidable interface represents objects that can be collided with.
 */
public interface Collidable {

    /**
     * @return the collision rectangle of the object.
     */
    Rectangle getCollisionRectangle();

    /**
     * Notifies the object that it has been hit at a given point by another object with a given velocity.
     * The object should compute the new velocity of the other object after the hit based on its specific properties
     * and the point of impact.
     *
     * @param hitter          The ball that hit the collidable object.
     * @param collisionPoint  The point at which the collision occurred.
     * @param currentVelocity The current velocity of the ball that hit the collidable object.
     * @return the new velocity of the ball after the collision
     */
    Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity);
}