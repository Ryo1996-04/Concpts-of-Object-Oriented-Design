import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Stack;

/**
 * p.7: iterator() is one of the Collection methods.
 * An Iterator walks through any Collection one element at a time.
 */
public class IteratorDemo {

    public static void main(String[] args) {
        List<String> hand = new ArrayList<>(List.of("7", "K", "2", "A", "7"));

        // 1. hasNext() / next(): the basic loop
        Iterator<String> it = hand.iterator();
        System.out.print("walk the hand:");
        while (it.hasNext()) {
            String card = it.next();
            System.out.print(" " + card);
        }
        System.out.println();

        // 2. The same loop works for a Set, which has no index (no get(i))
        Set<String> roster = new HashSet<>(Set.of("Ann", "Ben", "Cara"));
        System.out.print("walk the roster:");
        for (Iterator<String> r = roster.iterator(); r.hasNext();) {
            System.out.print(" " + r.next());
        }
        System.out.println();

        // 3. for-each is short for an iterator loop
        System.out.print("for-each:");
        for (String card : hand) {
            System.out.print(" " + card);
        }
        System.out.println();

        // 4. Removing while walking: use the iterator's remove()
        Iterator<String> remover = hand.iterator();
        while (remover.hasNext()) {
            if (remover.next().equals("7")) {
                remover.remove();
            }
        }
        System.out.println("after iterator.remove() of 7s: " + hand);

        // 5. Removing with the list's own remove() inside for-each throws
        List<String> again = new ArrayList<>(List.of("7", "K", "2", "A", "7"));
        try {
            for (String card : again) {
                if (card.equals("K")) {
                    again.remove(card);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("list.remove() inside for-each -> ConcurrentModificationException");
        }

        // 6. A Stack's iterator goes bottom -> top, not in pop order
        Stack<String> stack = new Stack<>();
        stack.push("Jim");
        stack.push("Jess");
        stack.push("Jill");
        System.out.print("stack iterator:");
        for (String name : stack) {
            System.out.print(" " + name);
        }
        System.out.print("   pop order:");
        while (!stack.empty()) {
            System.out.print(" " + stack.pop());
        }
        System.out.println();

        // 7. next() with nothing left throws
        Iterator<String> done = List.of("only").iterator();
        done.next();
        System.out.println("hasNext() after the last one: " + done.hasNext());
        try {
            done.next();
        } catch (java.util.NoSuchElementException e) {
            System.out.println("next() past the end -> NoSuchElementException");
        }
    }
}
