// 212332738 Maayan Malekan.

package geometry;
import java.util.List;

/**
 * The geometry.Rectangle class represents a geometric rectangle defined by an upper-left point, width, and height.
 * It provides methods to retrieve information about the rectangle and to calculate intersection points with a line.
 */
public class Rectangle {
    private Point upperLeft;
    private double width;
    private double height;
    private Line[] edges;

    /**
     * Constructs a rectangle with the specified upper-left point, width, and height.
     *
     * @param upperLeft the upper-left point of the rectangle
     * @param width     the width of the rectangle
     * @param height    the height of the rectangle
     */
    public Rectangle(Point upperLeft, double width, double height) {
        this.upperLeft = new Point(upperLeft);
        this.width = width;
        this.height = height;
        edges = new Line[4];
        initEdge();
    }

    /**
     * Constructs a copy of the given rectangle.
     *
     * @param other the rectangle to copy
     */
    public Rectangle(Rectangle other) {
        this.upperLeft = new Point(other.upperLeft);
        this.width = other.width;
        this.height = other.height;
        edges = new Line[4];
        initEdge();
    }

    /**
     * Initializes the edges of the rectangle.
     * Four edges (top, bottom, left, right) are created based on the upper-left point, width, and height.
     */
    private void initEdge() {
        Point upperRight = new Point(upperLeft.getX() + width, upperLeft.getY());
        Point downRight = new Point(upperLeft.getX() + width, upperLeft.getY() + height);
        Point downLeft = new Point(upperLeft.getX(), upperLeft.getY() + height);
        Line up = new Line(upperLeft, upperRight);
        Line down = new Line(downLeft, downRight);
        Line left = new Line(upperLeft, downLeft);
        Line right = new Line(upperRight, downRight);
        edges[0] = up;
        edges[1] = down;
        edges[2] = left;
        edges[3] = right;
    }

    /**
     * Returns the upper-left point of the rectangle.
     *
     * @return the upper-left point of the rectangle
     */
    public Point getUpperLeft() {
        return upperLeft;
    }

    /**
     * Returns the width of the rectangle.
     *
     * @return the width of the rectangle
     */
    public double getWidth() {
        return width;
    }

    /**
     * Returns the height of the rectangle.
     *
     * @return the height of the rectangle
     */
    public double getHeight() {
        return height;
    }

    /**
     * Sets the upper-left point of the rectangle.
     *
     * @param upperLeft the new upper-left point of the rectangle
     */
    public void setUpperLeft(Point upperLeft) {
        this.upperLeft = upperLeft;
    }

    /**
     * Finds intersection points between the rectangle and a given line.
     * Returns a list of points where the line intersects with any of the rectangle's edges.
     *
     * @param line the line to intersect with the rectangle
     * @return a list of intersection points with the rectangle's edges
     */
    public List<Point> intersectionPoints(Line line) {
        java.util.List<Point> points = new java.util.ArrayList<>();
        for (Line edge : edges) {
            if (line.intersectionWith(edge) != null) {
                points.add(line.intersectionWith(edge));
            }
        }
        return points;
    }

    /**
     * Returns the array of edges (lines) of the rectangle.
     *
     * @return the array of edges (lines) of the rectangle
     */
    public Line[] getEdges() {
        return edges;
    }
}