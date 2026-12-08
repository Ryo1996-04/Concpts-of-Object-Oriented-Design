// Class demo (Week 11, 2026-11-24): one node = data + link to the next node.
// The lecture skeleton was `public ... ; public Node<T> ...;` and the lecture version is longer;
// completed here with constructors and accessors (p.15 calls them getNextNode / setNextNode;
// the lecture code uses setNext, so the names here follow the lecture).
public class Node<T> {
    public T data;          // data portion
    public Node<T> next;    // link portion: reference to the next node (null = last)

    public Node(T data) {
        this(data, null);
    }

    public Node(T data, Node<T> next) {
        this.data = data;
        this.next = next;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public Node<T> getNext() {
        return next;
    }

    public void setNext(Node<T> next) {
        this.next = next;
    }
}
