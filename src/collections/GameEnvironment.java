// 212332738 Maayan Malekan.

package collections;
import geometry.Line;
import geometry.Point;
import logic.Collidable;
import logic.CollisionInfo;
import java.util.List;
import java.util.ArrayList;

/**
 * The collections.GameEnvironment class manages a collection of collidable objects and
 * provides methods to interact with these objects in the context of a game.
 */
public class GameEnvironment {
    private List<Collidable> collidables;

    /**
     * Constructs an empty collections.GameEnvironment.
     */
    public GameEnvironment() {
        collidables = new ArrayList<>();
    }

    /**
     * Constructs a collections.GameEnvironment with a specified list of collidables.
     *
     * @param collidables the initial list of collidable objects
     */
    public GameEnvironment(java.util.List<Collidable> collidables) {
        this.collidables = collidables;
    }

    /**
     * Adds a collidable object to the environment.
     *
     * @param c the collidable object to add
     */
    public void addCollidable(Collidable c) {
        collidables.add(c);
    }

    /**
     * Removes a collidable object from the game environment.
     *
     * @param c the collidable object to be removed
     */
    public void removeCollidable(Collidable c) {
        collidables.remove(c);
    }

    /**
     * Determines the closest collision that is going to occur along a given trajectory.
     *
     * @param trajectory the trajectory along which to check for collisions
     * @return the logic.CollisionInfo object containing details about the closest collision,
     *         or null if no collision occurs
     */
    public CollisionInfo getClosestCollision(Line trajectory) {
        if (collidables.isEmpty()) {
            return null;
        }
        Point collPoint = null;
        Collidable collObject = null;
        for (Collidable c : collidables) {
            // If there's no intersection with this object, skip to the next one
            if (trajectory.closestIntersectionToStartOfLine(c.getCollisionRectangle()) == null) {
                continue;
            }
            // If this is the first intersection found, set it as the closest
            if (collPoint == null) {
                collObject = c;
                collPoint = trajectory.closestIntersectionToStartOfLine(c.getCollisionRectangle());
                continue;
            }
            // If the new intersection is closer than the previously found one, update the closest point and object
            if (isCloser(trajectory.closestIntersectionToStartOfLine(c.getCollisionRectangle()),
                    collPoint, trajectory)) {
                collObject = c;
                collPoint = trajectory.closestIntersectionToStartOfLine(c.getCollisionRectangle());
            }
        }
        // If no collision object was found, return null
        if (collObject == null) {
            return null;
        }
        return new CollisionInfo(collPoint, collObject);
    }

    /**
     * Determines if the first point is closer to the start of the line than the second point.
     *
     * @param p1   the first point to compare
     * @param p2   the second point to compare
     * @param line the line from which distances are measured
     * @return true if the first point is closer to the start of the line than the second point
     */
    private boolean isCloser(Point p1, Point p2, Line line) {
        double dis1 = Math.sqrt(Math.pow(p1.getX() - line.start().getX(), 2)
                + Math.pow(p1.getY() - line.start().getY(), 2));
        double dis2 = Math.sqrt(Math.pow(p2.getX() - line.start().getX(), 2)
                + Math.pow(p2.getY() - line.start().getY(), 2));
        return (dis1 < dis2);
    }
}