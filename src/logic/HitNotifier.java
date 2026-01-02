// 212332738 Maayan Malekan.

package logic;

/**
 * The logic.HitNotifier interface represents objects that can notify registered
 * listeners about hit events.
 */
public interface HitNotifier {
    /**
     * Adds a hit listener to the notifier.
     *
     * @param hl the hit listener to add
     */
    void addHitListener(HitListener hl);

    /**
     * Removes a hit listener from the notifier.
     *
     * @param hl the hit listener to remove
     */
    void removeHitListener(HitListener hl);
}
