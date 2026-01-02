// 212332738 Maayan Malekan.

package geometry;

/**
 * The geometry.Line class represents a line segment in 2D space defined by two points.
 */
public class Line {
    private Point start;
    private Point end;
    private final double epsilon = 0.000001d;

    /**
     * Constructs a line segment with the given start and end points.
     *
     * @param start the start point of the line
     * @param end   the end point of the line
     */
    public Line(Point start, Point end) {
        this.start = new Point(start);
        this.end = new Point(end);
    }

    /**
     * Constructs a line segment with the given coordinates.
     *
     * @param x1 the x-coordinate of the start point
     * @param y1 the y-coordinate of the start point
     * @param x2 the x-coordinate of the end point
     * @param y2 the y-coordinate of the end point
     */
    public Line(double x1, double y1, double x2, double y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    /**
     * Constructs a copy of the given line segment.
     *
     * @param other the line segment to copy
     */
    public Line(Line other) {
        this.start = new Point(other.start);
        this.end = new Point(other.end);
    }

    /**
     * Returns the length of the line segment.
     *
     * @return the length of the line segment
     */
    public double length() {
        return start.distance(end);
    }

    /**
     * Returns the middle point of the line segment.
     *
     * @return the middle point of the line segment
     */
    public Point middle() {
        return new Point((start.getX() + end.getX()) / 2, (start.getY() + end.getY()) / 2);
    }

    /**
     * Returns the start point of the line segment.
     *
     * @return the start point of the line segment
     */
    public Point start() {
        return start;
    }

    /**
     * Returns the end point of the line segment.
     *
     * @return the end point of the line segment
     */
    public Point end() {
        return end;
    }

    /**
     * Checks if this line segment is equal to another line segment.
     *
     * @param other the other line segment to compare to
     * @return true if the line segments are equal, false otherwise
     */
    public boolean equals(Line other) {
        return (start.equals(other.start) && end.equals(other.end));
    }

    /**
     * Checks if this line segment intersects with another line segment.
     *
     * @param other the other line segment
     * @return true if the line segments intersect, false otherwise
     */
    public boolean isIntersecting(Line other) {
        double a = ((other.end.getX() - other.start.getX()) * (other.start.getY() - start.getY())
                - ((other.end.getY() - other.start.getY()) * (other.start.getX() - start.getX())));
        double b = ((other.end.getX() - other.start.getX()) * (end.getY() - start.getY()))
                - ((other.end.getY() - other.start.getY()) * (end.getX() - start.getX()));
        double c = ((end.getX() - start.getX()) * (other.start.getY() - start.getY()))
                - ((end.getY() - start.getY()) * (other.start.getX() - start.getX()));
        // Check if the other line segment is actually a point
        if (other.start.equals(other.end)) {
            // If both lines are points
            if (start.equals(end)) {
                return start.equals(other.start);
            }
            // If this line is vertical, check if the point lies on it
            if (Math.abs(start.getX() - end.getX()) <= epsilon) {
                if (smallerOrEqual(start.getY(), other.start.getY()) && smallerOrEqual(other.start.getY(), end.getY())
                        && Math.abs(other.start.getX() - start.getX()) <= epsilon) {
                    return true;
                }
            }
            // Check if the point lies on this line using the line equation
            if (Math.abs(other.start.getY() - ((this.slope() * other.start.getX()) + this.interceptForm())) < epsilon) {
                return (smallerOrEqual(start.getX(), other.start.getX())
                        && smallerOrEqual(other.start.getX(), end.getX()));
            }
            return false;
        }
        // Check if this line segment is actually a point
        if (start.equals(end)) {
            // If the other line is vertical, check if the point lies on it
            if (Math.abs(other.start.getX() - other.end.getX()) <= epsilon) {
                if (smallerOrEqual(other.start.getY(), start.getY()) && smallerOrEqual(start.getY(), other.end.getY())
                        && Math.abs(start.getX() - other.start.getX()) <= epsilon) {
                    return true;
                }
            }
            // Check if the point lies on the other line using the line equation
            if (Math.abs(start.getY() - ((other.slope() * start.getX()) + other.interceptForm())) < epsilon) {
                return (smallerOrEqual(other.start.getX(), start.getX())
                        && smallerOrEqual(start.getX(), other.end.getX()));
            }
            return false;
        }
        // Check if lines are collinear and overlapping
        if (Math.abs(a) <= epsilon && Math.abs(b) <= epsilon) {
            if (Math.abs(start.getX() - end.getX()) <= epsilon
                    && Math.abs(other.start.getX() - other.end.getX()) <= epsilon) {
                return ((smallerOrEqual(start.getY(), other.start.getY())
                        && smallerOrEqual(other.start.getY(), end.getY()))
                        || (smallerOrEqual(start.getY(), other.end.getY())
                        && smallerOrEqual(other.end.getY(), end.getY()))
                        || (smallerOrEqual(end.getY(), other.start.getY())
                        && smallerOrEqual(other.start.getY(), start.getY()))
                        || (smallerOrEqual(end.getY(), other.end.getY())
                        && smallerOrEqual(other.end.getY(), start.getY())));
            }
            if ((smallerOrEqual(start.getX(), other.start.getX()) && smallerOrEqual(other.start.getX(), end.getX()))
                    || (smallerOrEqual(start.getX(), other.end.getX()) && smallerOrEqual(other.end.getX(), end.getX()))
                    || (smallerOrEqual(end.getX(), other.start.getX())
                    && smallerOrEqual(other.start.getX(), start.getX()))
                    || (smallerOrEqual(end.getX(), other.end.getX())
                    && smallerOrEqual(other.end.getX(), start.getX()))) {
                return true;
            }
            return false;
        }
        // If slopes are not equal, check if they intersect within the segment boundaries
        if (Math.abs(b) <= epsilon) {
            return false;
        }
        return (smallerOrEqual(0, a / b) && smallerOrEqual(a / b, 1) && smallerOrEqual(0, c / b)
                && smallerOrEqual(c / b, 1));
    }

    /**
     * Finds the intersection point with another line segment.
     *
     * @param other the other line segment
     * @return the intersection point, or null if there is no intersection
     */
    public Point intersectionWith(Line other) {
        if (!this.isIntersecting(other)) {
            return null;
        }
        // Calculate parameters for intersection
        double a = ((other.end.getX() - other.start.getX()) * (other.start.getY() - start.getY())
                - ((other.end.getY() - other.start.getY()) * (other.start.getX() - start.getX())));
        double b = ((other.end.getX() - other.start.getX()) * (end.getY() - start.getY()))
                - ((other.end.getY() - other.start.getY()) * (end.getX() - start.getX()));
        // Check if the lines are collinear
        if (Math.abs(a) <= epsilon && Math.abs(b) <= epsilon) {
            // Handle special cases of collinear lines
            if (end.equals(other.start) || end.equals(other.end)) {
                return end;
            }
            if (start.equals(other.end) || start.equals(other.start)) {
                return start;
            }
            if (start.equals(end)) {
                return start;
            }
            if (other.start.equals(other.end)) {
                return other.start;
            }
            return null;
        }
        // Calculate intersection point
        double x = start.getX() + ((a / b) * (end.getX() - start.getX()));
        double y = start.getY() + ((a / b) * (end.getY() - start.getY()));
        return new Point(x, y);
    }

    /**
     * Calculates the slope of the line segment.
     *
     * @return the slope of the line segment
     */
    private double slope() {
        double deltaX = end.getX() - start.getX();
        double deltaY = end.getY() - start.getY();
        if (Math.abs(deltaX) <= epsilon) {
            return deltaY / Double.POSITIVE_INFINITY;
        }
        return deltaY / deltaX;
    }

    /**
     * Calculates the y-intercept of the line segment in slope-intercept form.
     *
     * @return the y-intercept of the line segment
     */
    private double interceptForm() {
        return start.getY() - (this.slope() * start.getX());
    }

    /**
     * Checks if the first double value is smaller than or equal to the second double value.
     * This method accounts for small floating-point precision errors.
     *
     * @param a The first double value.
     * @param b The second double value.
     * @return true if 'a' is smaller than or approximately equal to 'b', false otherwise.
     */
    private boolean smallerOrEqual(double a, double b) {
        return (a < b || Math.abs(a - b) < epsilon);
    }

    /**
     * Finds the closest intersection point of this line with a given rectangle.
     *
     * @param rect the rectangle to find intersections with
     * @return the closest intersection point, or null if there are no intersections
     */
    public Point closestIntersectionToStartOfLine(Rectangle rect) {
        if (rect.intersectionPoints(this).isEmpty()) {
            return null;
        }
        double minDistance = start.distance(rect.intersectionPoints(this).get(0));
        Point closest = rect.intersectionPoints(this).get(0);
        for (int i = 1; i < rect.intersectionPoints(this).size(); i++) {
            if (start.distance(rect.intersectionPoints(this).get(i)) < minDistance) {
                closest = rect.intersectionPoints(this).get(i);
                minDistance = distance(rect.intersectionPoints(this).get(i));
            }
        }
        return closest;
    }

    /**
     * Calculates the distance from the start point of the line to a given point.
     *
     * @param point the point to measure the distance to
     * @return the distance from the start point of the line to the given point
     */
    private double distance(Point point) {
        return Math.sqrt(Math.pow(start.getX() - point.getX(), 2) + Math.pow(start.getY() - point.getY(), 2));
    }
}