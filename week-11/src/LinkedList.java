// Class demo (Week 11, 2026-11-24): a singly linked list that starts from head.
// Constructor and add() follow the lecture code; the other methods are extras for practice.
// Not java.util.LinkedList: this is our own class with the same name.
public class LinkedList<T> {
    public Node<T> head;    // first node (header); null when the list is empty

    public LinkedList() { head = null; }

    // Lecture version of add (typos fixed: = -> ==, setNode -> setNext, NewNode -> newNode).
    // It adds at the FRONT: the new node becomes the head.
    // Order matters: link the new node to the old head first, then move head.
    // If head moved first, nothing would point to the old nodes any more and they would be lost (GC).
    public void add(T data) {
        Node<T> newNode = new Node<>(data);

        if (head == null) head = newNode;
        else {
            newNode.setNext(head);
            head = newNode;
        }
    }

    // Lecture display(), with the logic bugs fixed:
    //   lecture: Node currentNode = head; while (currentNode.getNext() != null) { system.out.print(...); }
    //   1. system -> System (compile error)
    //   2. the loop never moved: add currentNode = currentNode.getNext()
    //   3. getNext() != null stops before the last node; check currentNode != null instead
    //      (this also avoids a NullPointerException when the list is empty)
    //   4. raw Node -> Node<T>
    public void display() {
        Node<T> currentNode = head;
        while (currentNode != null) {
            System.out.print(currentNode.getData() + " ");
            currentNode = currentNode.getNext();
        }
        System.out.println();
    }

    // Lecture main (rags is just the parameter name; args is the usual name)
    public static void main(String rags[]) {
        LinkedList<Integer> in = new LinkedList<>();
        in.add(12);
        in.add(21);
        in.add(55);
        in.add(25);
        in.add(10);
        in.display();
    }

    // Not in the lecture: add at the END by walking to the node whose next is null
    public void addLast(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node<T> current = head;
        while (current.getNext() != null) {
            current = current.getNext();
        }
        current.setNext(newNode);
    }

    // The wrong order, kept only to show what goes wrong
    public void addFirstWrongOrder(T data) {
        Node<T> newNode = new Node<>(data);
        head = newNode;          // old list: no reference left -> garbage
        newNode.setNext(head);   // head is newNode now, so newNode points to itself
    }

    // Print at most `limit` nodes (safe even if the list loops back on itself)
    public void printFirst(int limit) {
        Node<T> current = head;
        for (int i = 0; i < limit && current != null; i++) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println(current == null ? "null" : "...");
    }

    // Remove the first node holding `data`; returns true if one was removed
    public boolean remove(T data) {
        if (head == null) {
            return false;
        }
        if (head.data.equals(data)) {
            head = head.next;
            return true;
        }
        Node<T> current = head;
        while (current.next != null) {
            if (current.next.data.equals(data)) {
                current.next = current.next.next;   // skip over the removed node
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public int size() {
        int count = 0;
        for (Node<T> current = head; current != null; current = current.next) {
            count++;
        }
        return count;
    }

    // Visit every node from head until null
    public void print() {
        Node<T> current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
}
