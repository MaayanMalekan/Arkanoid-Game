// 212332738 Maayan Malekan.

package geometry;

/**
 * Represents the velocity of an object in a 2D space.
 * The velocity is represented by its components dx and dy, which denote the change in position per time unit
 * along the x-axis and y-axis, respectively.
 */
public class Velocity {
    private double dx;
    private double dy;

    /**
     * Constructs a geometry.Velocity object with the specified components.
     *
     * @param dx the change in position along the x-axis
     * @param dy the change in position along the y-axis
     */
    public Velocity(double dx, double dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * Constructs a geometry.Velocity object that is a copy of the given velocity.
     *
     * @param velocity the velocity to copy
     */
    public Velocity(Velocity velocity) {
        this.dx = velocity.dx;
        this.dy = velocity.dy;
    }

    /**
     * Creates a new geometry.Velocity object from the given angle and speed.
     *
     * @param angle the angle of movement in degrees
     * @param speed the speed of movement
     * @return a new geometry.Velocity object based on the given angle and speed
     */
    public static Velocity fromAngleAndSpeed(double angle, double speed) {
        double radians = Math.toRadians(angle);
        double dx = Math.cos(radians) * speed;
        double dy = Math.sin(radians) * speed;
        return new Velocity(dx, dy);
    }

    /**
     * Sets the change in position along the x-axis.
     *
     * @param dx the new value of the change in position along the x-axis
     */
    public void setDx(double dx) {
        this.dx = dx;
    }

    /**
     * Sets the change in position along the y-axis.
     *
     * @param dy the new value of the change in position along the y-axis
     */
    public void setDy(double dy) {
        this.dy = dy;
    }

    /**
     * Returns the change in position along the x-axis.
     *
     * @return the change in position along the x-axis
     */
    public double getDx() {
        return dx;
    }

    /**
     * Returns the change in position along the y-axis.
     *
     * @return the change in position along the y-axis
     */
    public double getDy() {
        return dy;
    }

    /**
     * Applies the velocity to a given point, returning a new point with the updated position.
     *
     * @param p the point to which the velocity will be applied
     * @return a new geometry.Point object with the updated position
     */
    public Point applyToPoint(Point p) {
        return new Point(p.getX() + dx, p.getY() + dy);
    }
}