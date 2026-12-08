import java.util.Arrays;

/**
 * Whiteboard 2026-11-24: how a resizable array (ArrayList, Vector) grows.
 * A is full (length 5) -> make B (length 10) -> copy each element -> A now refers to B.
 */
public class GrowArray {

    public static void main(String[] args) {
        // 1. By hand: the arrows on the whiteboard
        int[] a = { 1, 2, 3, 4, 5 };
        int[] b = new int[a.length * 2];
        for (int i = 0; i < a.length; i++) {
            b[i] = a[i];
        }
        System.out.println("by hand:        " + Arrays.toString(b) + " length " + b.length);

        // 2. One line: Arrays.copyOf(A, A.length * 2)
        int[] old = { 1, 2, 3, 4, 5 };
        int[] grown = Arrays.copyOf(old, old.length * 2);
        System.out.println("Arrays.copyOf:  " + Arrays.toString(grown) + " length " + grown.length);
        System.out.println("same array object? " + (old == grown));

        // 3. Usually the result goes back into the same variable: A = Arrays.copyOf(A, ...)
        String[] hand = { "7", "K", "2", "A", "7" };
        hand = Arrays.copyOf(hand, hand.length * 2);
        hand[5] = "Q";
        System.out.println("String[] grown: " + Arrays.toString(hand) + " length " + hand.length);
    }
}
