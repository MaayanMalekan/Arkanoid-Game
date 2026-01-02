// 212332738 Maayan Malekan.

package sprites;
import biuoop.DrawSurface;
import geometry.Point;
import geometry.Rectangle;
import java.awt.Color;

/**
 * The frameBlock class represents a special type of block used for framing in the game.
 * It inherits properties and behaviors from the sprites.Block class.
 */
public class FrameBlock extends Block {

    /**
     * Constructs a frameBlock with a specified collision rectangle and color.
     *
     * @param collisionRectangle the rectangle representing the block's collision area
     * @param color              the color of the block
     */
    public FrameBlock(Rectangle collisionRectangle, Color color) {
        super(collisionRectangle, color);
    }

    /**
     * Constructs a frameBlock with a specified upper-left point, width, height, and color.
     *
     * @param upperLeft the upper-left point of the block's collision rectangle
     * @param width     the width of the block's collision rectangle
     * @param height    the height of the block's collision rectangle
     * @param color     the color of the block
     */
    public FrameBlock(Point upperLeft, double width, double height, java.awt.Color color) {
        super(upperLeft, width, height, color);
    }

    @Override
    public void drawOn(DrawSurface surface) {
        int x = (int) Math.round(super.getCollisionRectangle().getUpperLeft().getX());
        int y = (int) Math.round(super.getCollisionRectangle().getUpperLeft().getY());
        surface.setColor(super.getColor());
        surface.fillRectangle(x, y, (int) super.getCollisionRectangle().getWidth(),
                (int) super.getCollisionRectangle().getHeight());

    }
}