// 212332738 Maayan Malekan.

package collections;
import biuoop.DrawSurface;
import sprites.Sprite;

/**
 * The collections.SpriteCollection class represents a collection of sprites.
 * It provides methods to add sprites, update their state, and draw them on a DrawSurface.
 */
public class SpriteCollection {
    private java.util.List<Sprite> sprites;

    /**
     * Constructs an empty sprite collection.
     */
    public SpriteCollection() {
        sprites = new java.util.ArrayList<>();
    }

    /**
     * Constructs a sprite collection initialized with the provided list of sprites.
     *
     * @param sprites the initial list of sprites to add to the collection
     */
    public SpriteCollection(java.util.List<Sprite> sprites) {
        this.sprites = sprites;
    }

    /**
     * Adds a sprite to the collection.
     *
     * @param s the sprite to add
     */
    public void addSprite(Sprite s) {
        sprites.add(s);
    }

    /**
     * Removes a sprite object from the sprite collection.
     *
     * @param s the sprite object to be removed
     */
    public void removeSprite(Sprite s) {
        sprites.remove(s);
    }

    /**
     * Notifies all sprites in the collection that time has passed.
     * This method typically updates the state of each sprite.
     */
    public void notifyAllTimePassed() {
        java.util.List<Sprite> spritesCopy = new java.util.ArrayList<>(sprites);
        for (Sprite s : spritesCopy) {
            s.timePassed();
        }
    }

    /**
     * Draws all sprites in the collection on the given DrawSurface.
     *
     * @param d the DrawSurface to draw on
     */
    public void drawAllOn(DrawSurface d) {
        for (Sprite s : sprites) {
            s.drawOn(d);
        }
    }
}