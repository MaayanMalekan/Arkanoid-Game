// 212332738 Maayan Malekan.

package logic;
import geometry.Point;

/**
 * The logic.CollisionInfo class holds information about a collision,
 * including the collision point and the collidable object.
 */
public class CollisionInfo {

    private Point collisionPoint;
    private Collidable collisionObject;

    /**
     * Constructs a logic.CollisionInfo object with the specified collision point and collidable object.
     *
     * @param collisionPoint  the point where the collision occurs
     * @param collisionObject the collidable object involved in the collision
     */
    public CollisionInfo(Point collisionPoint, Collidable collisionObject) {
        this.collisionPoint = new Point(collisionPoint);
        this.collisionObject = collisionObject;
    }

    /**
     * Returns the point where the collision occurs.
     *
     * @return the collision point
     */
    public Point collisionPoint() {
        return collisionPoint;
    }

    /**
     * Returns the collidable object involved in the collision.
     *
     * @return the collidable object
     */
    public Collidable collisionObject() {
        return collisionObject;
    }
}