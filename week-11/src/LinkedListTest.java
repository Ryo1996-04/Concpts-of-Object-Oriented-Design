// Class demo (Week 11, 2026-11-24): uses our own Node<T> and LinkedList<T>.
public class LinkedListTest {
    public static void main(String[] args) {
        // Lecture add(): every new element goes to the front
        LinkedList<String> list = new LinkedList<>();
        list.add("Amy");
        list.add("Ben");
        list.add("Cara");
        System.out.print("add Amy, Ben, Cara:     ");
        list.print();

        // addLast (extra): goes to the end
        list.addLast("Zoe");
        System.out.print("addLast Zoe:            ");
        list.print();

        System.out.println("remove Ben: " + list.remove("Ben"));
        list.print();
        System.out.println("size = " + list.size() + ", head = " + list.head.data);

        // Insert order: right (lecture add) vs wrong
        LinkedList<String> right = new LinkedList<>();
        right.add("Ben");
        right.add("Amy");
        right.add("New");
        System.out.print("right order: ");
        right.printFirst(6);

        LinkedList<String> wrong = new LinkedList<>();
        wrong.add("Ben");
        wrong.add("Amy");
        wrong.addFirstWrongOrder("New");
        System.out.print("wrong order: ");
        wrong.printFirst(6);

        LinkedList<Integer> numbers = new LinkedList<>();
        numbers.add(10);    // autoboxing: int -> Integer
        numbers.add(20);
        numbers.print();
    }
}
