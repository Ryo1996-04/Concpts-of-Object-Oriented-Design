/** p.6, p.11-13, p.32: three countDown versions, a call/return trace, and what each does with 0. */
public class CountDown {

    /** p.6: base case is integer == 1. */
    public static void countDownP6(int integer) {
        if (integer == 1) {
            System.out.println(integer);
        } else {
            System.out.println(integer);
            countDownP6(integer - 1);
        }
    }

    /** p.11: print first, recurse only while integer > 1. */
    public static void countDownP11(int integer) {
        System.out.println(integer);
        if (integer > 1) {
            countDownP11(integer - 1);
        }
    }

    /** p.32: tail recursion, the recursive call is the last action. */
    public static void countDownP32(int integer) {
        if (integer >= 1) {
            System.out.println(integer);
            countDownP32(integer - 1);
        }
    }

    /** p.12-13: show the call going in (push) and returning (pop). */
    public static void countDownTrace(int integer, int depth) {
        String indent = "  ".repeat(depth);
        System.out.println(indent + "push countDown(" + integer + ")  -> display " + integer);
        if (integer > 1) {
            countDownTrace(integer - 1, depth + 1);
        }
        System.out.println(indent + "pop  countDown(" + integer + ")  return to caller");
    }

    public static void main(String[] args) {
        System.out.println("== p.6 countDown(3) ==");
        countDownP6(3);
        System.out.println("== p.11 countDown(3) ==");
        countDownP11(3);
        System.out.println("== p.32 countDown(3) ==");
        countDownP32(3);

        System.out.println();
        System.out.println("== p.12-13 trace, main calls countDown(3) ==");
        countDownTrace(3, 0);
        System.out.println("back in main");

        System.out.println();
        System.out.println("== what happens with 0? ==");
        System.out.print("p.11 countDown(0): ");
        countDownP11(0);
        System.out.print("p.32 countDown(0): ");
        countDownP32(0);
        System.out.println("(prints nothing)");
        try {
            countDownQuiet(0);
        } catch (StackOverflowError e) {
            System.out.println("p.6 countDown(0): StackOverflowError (never reaches integer == 1)");
        }
    }

    /** Same logic as p.6 without printing, so the infinite recursion does not flood the console. */
    private static void countDownQuiet(int integer) {
        if (integer == 1) {
            return;
        }
        countDownQuiet(integer - 1);
    }
}
