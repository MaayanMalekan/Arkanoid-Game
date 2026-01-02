// 212332738 Maayan Malekan.

package utils;

/**
 * A utils.Counter class that maintains an integer count.
 */
public class Counter {
    private int count;

    /**
     * Constructs a utils.Counter with an initial count of 0.
     */
    public Counter() {
        count = 0;
    }

    /**
     * Increases the current count by the specified number.
     *
     * @param number the number to increase the count by
     */
    public void increase(int number) {
        count += number;
    }

    /**
     * Decreases the current count by the specified number.
     *
     * @param number the number to decrease the count by
     */
    public void decrease(int number) {
        count -= number;
    }

    /**
     * Returns the current count.
     *
     * @return the current count
     */
    public int getValue() {
        return count;
    }
}