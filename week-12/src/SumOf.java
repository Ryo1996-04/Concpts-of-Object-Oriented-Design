/** p.9-10: recursive method that returns a value (1 + 2 + ... + n), and a missing base case. */
public class SumOf {

    /** p.9. Precondition: n > 0. */
    public static int sumOf(int n) {
        int sum;
        if (n == 1) {
            sum = 1;                 // base case
        } else {
            sum = sumOf(n - 1) + n;  // recursive call
        }
        return sum;
    }

    /** Shows how the returned values build the answer on the way back. */
    public static int sumOfTrace(int n, String indent) {
        if (n == 1) {
            System.out.println(indent + "sumOf(1) = 1  (base case)");
            return 1;
        }
        System.out.println(indent + "sumOf(" + n + ") waits for sumOf(" + (n - 1) + ")");
        int smaller = sumOfTrace(n - 1, indent + "  ");
        int sum = smaller + n;
        System.out.println(indent + "sumOf(" + n + ") = " + smaller + " + " + n + " = " + sum);
        return sum;
    }

    /** p.10: no base case at all -> infinite recursion. */
    public static int sumNoBase(int n) {
        return sumNoBase(n - 1) + n;
    }

    private static int depth = 0;

    /** Counts how deep the calls go before the stack runs out. */
    private static void goDeeper() {
        depth++;
        goDeeper();
    }

    public static void main(String[] args) {
        sumOfTrace(4, "");
        System.out.println("sumOf(100) = " + sumOf(100) + "  (formula n(n+1)/2 = " + 100 * 101 / 2 + ")");

        try {
            sumOf(0);   // breaks the precondition: 0, -1, -2, ... never hits n == 1
        } catch (StackOverflowError e) {
            System.out.println("sumOf(0): StackOverflowError");
        }
        try {
            sumNoBase(3);
        } catch (StackOverflowError e) {
            System.out.println("sumNoBase(3): StackOverflowError");
        }
        try {
            goDeeper();
        } catch (StackOverflowError e) {
            System.out.println("the stack ran out after about " + (depth / 1000) * 1000 + " calls (varies by JVM and -Xss)");
        }
    }
}
