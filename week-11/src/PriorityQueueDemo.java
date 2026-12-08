import java.util.PriorityQueue;

/**
 * p.34-36: PriorityQueue removes the highest-priority element first.
 * With String, "highest priority" means smallest by compareTo (alphabetical).
 * The ER example uses a Comparable Patient: lower level = more urgent.
 */
public class PriorityQueueDemo {

    static class Patient implements Comparable<Patient> {
        private final String name;
        private final int level; // 1 = most urgent

        Patient(String name, int level) {
            this.name = name;
            this.level = level;
        }

        @Override
        public int compareTo(Patient other) {
            return Integer.compare(this.level, other.level);
        }

        @Override
        public String toString() {
            return name + "(" + level + ")";
        }
    }

    public static void main(String[] args) {
        // The slide's example (p.35)
        PriorityQueue<String> myPriorityQueue = new PriorityQueue<>();
        myPriorityQueue.add("Jane");
        myPriorityQueue.add("Jim");
        myPriorityQueue.add("Jill");
        String name = myPriorityQueue.remove();
        System.out.println("remove() returned " + name);
        myPriorityQueue.add(name);
        myPriorityQueue.add("Jess");

        System.out.println("println: " + myPriorityQueue);
        System.out.print("poll() one by one:");
        while (!myPriorityQueue.isEmpty()) {
            System.out.print(" " + myPriorityQueue.poll());
        }
        System.out.println();

        // println shows the inner order, which is not always sorted
        PriorityQueue<Integer> numbers = new PriorityQueue<>();
        for (int n : new int[] { 5, 1, 4, 2, 3 }) {
            numbers.add(n);
        }
        System.out.println("\nadd 5 1 4 2 3, println: " + numbers);
        System.out.print("poll() one by one:");
        while (!numbers.isEmpty()) {
            System.out.print(" " + numbers.poll());
        }
        System.out.println("\n");

        // Hospital ER: arrival order does not matter, urgency does
        PriorityQueue<Patient> er = new PriorityQueue<>();
        er.add(new Patient("Amy", 3));   // arrived first, sprained ankle
        er.add(new Patient("Bob", 1));   // heart attack
        er.add(new Patient("Cid", 2));
        System.out.print("ER treats:");
        while (!er.isEmpty()) {
            System.out.print(" " + er.poll());
        }
        System.out.println();
    }
}
