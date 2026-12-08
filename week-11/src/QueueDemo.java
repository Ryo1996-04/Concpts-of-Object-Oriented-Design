import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Queue;

/**
 * p.22-28: the ADT Queue example written with java.util.Queue.
 * enqueue -> offer, getFront -> peek, dequeue -> poll.
 */
public class QueueDemo {

    public static void main(String[] args) {
        Queue<String> myQueue = new LinkedList<>();
        myQueue.offer("Jim");
        myQueue.offer("Jess");
        myQueue.offer("Jill");
        myQueue.offer("Jane");
        myQueue.offer("Joe");
        System.out.println("queue (front -> back): " + myQueue);

        String front = myQueue.peek();
        System.out.println(front + " is at the front of the queue.");

        front = myQueue.poll();
        System.out.println(front + " is removed from the queue.");

        myQueue.offer("Jerry");

        front = myQueue.peek();
        System.out.println(front + " is at the front of the queue.");

        front = myQueue.poll();
        System.out.println(front + " is removed from the queue.");
        System.out.println("queue now: " + myQueue);

        // Two styles on an empty queue: one returns null, the other throws
        Queue<String> empty = new LinkedList<>();
        System.out.println("\nempty.poll()  -> " + empty.poll());
        System.out.println("empty.peek()  -> " + empty.peek());
        try {
            empty.remove();
        } catch (NoSuchElementException e) {
            System.out.println("empty.remove() -> NoSuchElementException");
        }
        try {
            empty.element();
        } catch (NoSuchElementException e) {
            System.out.println("empty.element() -> NoSuchElementException");
        }
    }
}
