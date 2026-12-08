/**
 * p.12-15 and the class discussion: how nodes are linked, starting from the head.
 * A minimal singly linked list (the classroom roll call with names).
 */
public class MyLinkedList<T> {

    // One node = a box cut in half: data | link to the next node
    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> head;   // the first node (header); null when the list is empty
    private int size;

    // New node becomes the head: point it at the old head, then move head
    public void addFirst(T value) {
        Node<T> node = new Node<>(value);
        node.next = head;
        head = node;
        size++;
    }

    // Walk from head to the last node (next == null), then hang the new node there
    public void addLast(T value) {
        Node<T> node = new Node<>(value);
        if (head == null) {
            head = node;
        } else {
            Node<T> current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = node;
        }
        size++;
    }

    // Insert after the first node holding `target`: only two links change
    public void insertAfter(T target, T value) {
        for (Node<T> current = head; current != null; current = current.next) {
            if (current.data.equals(target)) {
                Node<T> node = new Node<>(value);
                node.next = current.next;
                current.next = node;
                size++;
                return;
            }
        }
    }

    // get(i): no jumping, follow next i times (sequential access)
    public T get(int index) {
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("head -> ");
        for (Node<T> current = head; current != null; current = current.next) {
            sb.append("[").append(current.data).append("] -> ");
        }
        return sb.append("null").toString();
    }

    public static void main(String[] args) {
        MyLinkedList<String> roll = new MyLinkedList<>();
        System.out.println("empty:            " + roll);
        roll.addLast("Ben");
        roll.addLast("Cara");
        System.out.println("addLast Ben, Cara " + roll);
        roll.addFirst("Amy");
        System.out.println("addFirst Amy      " + roll);
        roll.insertAfter("Ben", "Bob");
        System.out.println("insert Bob after Ben " + roll);
        System.out.println("get(2) = " + roll.get(2) + ", size = " + roll.size);
    }
}
