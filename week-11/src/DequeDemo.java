import java.util.ArrayDeque;
import java.util.Deque;

/**
 * p.29-33: the "Output?" question from p.31 written with java.util.Deque.
 * addToFront -> addFirst, addToBack -> addLast, getFront -> getFirst,
 * removeFront -> removeFirst, removeBack -> removeLast.
 */
public class DequeDemo {

    public static void main(String[] args) {
        Deque<String> myDeque = new ArrayDeque<>();

        myDeque.addFirst("Jim");
        System.out.println("addFirst(Jim)      " + myDeque);
        myDeque.addLast("Jess");
        System.out.println("addLast(Jess)      " + myDeque);
        myDeque.addFirst("Jill");
        System.out.println("addFirst(Jill)     " + myDeque);
        myDeque.addLast("Jane");
        System.out.println("addLast(Jane)      " + myDeque);

        String name = myDeque.getFirst();
        System.out.println("getFirst() = " + name + "    " + myDeque);
        myDeque.addLast(name);
        System.out.println("addLast(name)      " + myDeque);
        myDeque.removeFirst();
        System.out.println("removeFirst()      " + myDeque);
        myDeque.addFirst(myDeque.removeLast());
        System.out.println("addFirst(removeLast()) " + myDeque);

        // The same ArrayDeque can act as a stack (one end) or a queue (two ends)
        Deque<String> stack = new ArrayDeque<>();
        stack.push("A");
        stack.push("B");
        System.out.println("\nas a stack: push A, push B -> pop() = " + stack.pop());

        Deque<String> queue = new ArrayDeque<>();
        queue.offer("A");
        queue.offer("B");
        System.out.println("as a queue: offer A, offer B -> poll() = " + queue.poll());
    }
}
