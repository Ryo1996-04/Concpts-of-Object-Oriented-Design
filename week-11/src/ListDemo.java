import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

/** p.9-16: three List implementations, autoboxing, and Vector capacity growth. */
public class ListDemo {

    public static void main(String[] args) {
        // The variable type is the interface List; the object is a concrete class
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        for (int i = 1; i <= 3; i++) {
            arrayList.add(i * 10);   // autoboxing: int -> Integer
            linkedList.add(i * 10);
        }
        arrayList.add(10);           // duplicates are allowed in a List
        System.out.println("ArrayList:  " + arrayList + ", index 0 = " + arrayList.get(0));
        System.out.println("LinkedList: " + linkedList);

        // LinkedList is doubly linked: it can work at both ends
        LinkedList<String> chain = new LinkedList<>(List.of("B", "C"));
        chain.addFirst("A");
        chain.addLast("D");
        System.out.println("chain: " + chain + ", first = " + chain.getFirst() + ", last = " + chain.getLast());

        // Vector: default capacity 10, doubles when it needs more room (p.10-11)
        Vector<Integer> v = new Vector<>();
        System.out.println("new Vector: size " + v.size() + ", capacity " + v.capacity());
        for (int i = 0; i < 11; i++) {
            v.add(i);
        }
        System.out.println("after 11 adds: size " + v.size() + ", capacity " + v.capacity());

        Vector<Integer> stepped = new Vector<>(4, 3); // initial 4, grow by 3
        for (int i = 0; i < 5; i++) {
            stepped.add(i);
        }
        System.out.println("Vector(4, 3) after 5 adds: capacity " + stepped.capacity());
    }
}
