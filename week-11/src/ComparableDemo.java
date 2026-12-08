import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

/**
 * p.34: "By making the objects Comparable, we can hide this detail in the objects' method compareTo".
 * Drink implements Comparable<Drink>: a drink that takes less time to make comes first.
 */
public class ComparableDemo {

    static class Drink implements Comparable<Drink> {
        private final String name;
        private final int minutes;   // time to make it

        Drink(String name, int minutes) {
            this.name = name;
            this.minutes = minutes;
        }

        // negative: this comes first, 0: same, positive: other comes first
        @Override
        public int compareTo(Drink other) {
            return Integer.compare(this.minutes, other.minutes);
        }

        @Override
        public String toString() {
            return name + "(" + minutes + "m)";
        }
    }

    // A class that does NOT implement Comparable
    static class Cup {
        final String name;

        Cup(String name) {
            this.name = name;
        }
    }

    public static void main(String[] args) {
        Drink latte = new Drink("Latte", 4);
        Drink drip = new Drink("Drip", 1);
        Drink frapp = new Drink("Frappuccino", 6);

        System.out.println("drip.compareTo(latte)  = " + drip.compareTo(latte));
        System.out.println("latte.compareTo(latte) = " + latte.compareTo(latte));
        System.out.println("frapp.compareTo(latte) = " + frapp.compareTo(latte));

        List<Drink> orders = new ArrayList<>(List.of(latte, frapp, drip));
        System.out.println("\norder of arrival: " + orders);
        Collections.sort(orders);                         // uses compareTo
        System.out.println("Collections.sort: " + orders);
        System.out.println("Collections.max:  " + Collections.max(orders));

        PriorityQueue<Drink> bar = new PriorityQueue<>();  // uses compareTo
        bar.add(latte);
        bar.add(frapp);
        bar.add(drip);
        System.out.print("PriorityQueue poll order:");
        while (!bar.isEmpty()) {
            System.out.print(" " + bar.poll());
        }
        System.out.println();

        // Without Comparable, a PriorityQueue does not know how to order the objects
        PriorityQueue<Cup> cups = new PriorityQueue<>();
        try {
            cups.add(new Cup("A"));      // fails already: PriorityQueue checks Comparable on add
        } catch (ClassCastException e) {
            System.out.println("\nPriorityQueue<Cup>.add -> ClassCastException (Cup is not Comparable)");
        }
    }
}
