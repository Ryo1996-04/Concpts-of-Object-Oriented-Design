/** p.32-33: tail recursion vs a loop, and indirect / mutual recursion (A calls B, B calls A). */
public class IndirectRecursion {

    /** Mutual recursion: isEven calls isOdd, isOdd calls isEven. Precondition: n >= 0. */
    public static boolean isEven(int n) {
        if (n == 0) {
            return true;
        }
        return isOdd(n - 1);
    }

    public static boolean isOdd(int n) {
        if (n == 0) {
            return false;
        }
        return isEven(n - 1);
    }

    /** Indirect chain A -> B -> C -> A, stops when n reaches 0. */
    public static void methodA(int n) {
        if (n <= 0) {
            System.out.println("stop");
            return;
        }
        System.out.print("A(" + n + ") -> ");
        methodB(n - 1);
    }

    public static void methodB(int n) {
        if (n <= 0) {
            System.out.println("stop");
            return;
        }
        System.out.print("B(" + n + ") -> ");
        methodC(n - 1);
    }

    public static void methodC(int n) {
        if (n <= 0) {
            System.out.println("stop");
            return;
        }
        System.out.print("C(" + n + ") -> ");
        methodA(n - 1);
    }

    /** p.32 tail-recursive countDown turned into a loop: the parameter change becomes the loop update. */
    public static void countDownLoop(int integer) {
        while (integer >= 1) {
            System.out.print(integer + " ");
            integer = integer - 1;
        }
        System.out.println();
    }

    /** Not tail recursion: after the recursive call returns, there is still "n *" left to do. */
    public static long factNotTail(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factNotTail(n - 1);
    }

    /** Tail recursion: carry the partial answer in a parameter, the call is the very last action. */
    public static long factTail(int n, long accumulator) {
        if (n <= 1) {
            return accumulator;
        }
        return factTail(n - 1, n * accumulator);
    }

    public static void main(String[] args) {
        System.out.println("isEven(10) = " + isEven(10) + ", isOdd(7) = " + isOdd(7));
        methodA(7);
        System.out.print("countDown as a loop: ");
        countDownLoop(5);
        System.out.println("5! not tail = " + factNotTail(5) + ", tail = " + factTail(5, 1));
        try {
            isEven(1_000_000);
        } catch (StackOverflowError e) {
            System.out.println("isEven(1000000): StackOverflowError (Java does not optimize tail calls)");
        }
    }
}
