import java.util.Stack;

/** p.17-19: Stack is LIFO; push / peek / pop with the Jim, Jess, Jill, Jane, Joe example. */
public class StackDemo {

    public static void main(String[] args) {
        Stack<String> stringStack = new Stack<>();
        stringStack.push("Jim");
        stringStack.push("Jess");
        stringStack.push("Jill");
        stringStack.push("Jane");
        stringStack.push("Joe");
        System.out.println("stack (bottom -> top): " + stringStack);

        String top = stringStack.peek();
        System.out.println(top + " is at the top of the stack.");

        top = stringStack.pop();
        System.out.println(top + " is removed from the stack.");

        top = stringStack.peek();
        System.out.println(top + " is at the top of the stack.");

        top = stringStack.pop();
        System.out.println(top + " is removed from the stack.");

        System.out.println("stack now: " + stringStack + ", empty? " + stringStack.empty());
        System.out.println("search(\"Jim\") = " + stringStack.search("Jim") + " (1 = top)");
    }
}
