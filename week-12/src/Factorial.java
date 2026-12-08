/** p.4: factorial n! = n * (n-1)!, with 0! = 1 as the base case. Recursive vs iterative, call trace, int overflow. */
public class Factorial {

    /** Recursive version. Precondition: n >= 0. */
    public static long fact(int n) {
        if (n <= 1) {           // base case: 0! = 1! = 1
            return 1;
        }
        return n * fact(n - 1); // recursive call on a smaller, identical problem
    }

    /** Same answer with a loop (iterative). */
    public static long factLoop(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    /** int version, to show overflow after 12!. */
    public static int factInt(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factInt(n - 1);
    }

    /** Prints each call going down and each return coming back up. */
    public static long factTrace(int n, String indent) {
        System.out.println(indent + "fact(" + n + ") called");
        long result;
        if (n <= 1) {
            result = 1;
            System.out.println(indent + "base case -> return 1");
        } else {
            long smaller = factTrace(n - 1, indent + "    ");
            result = n * smaller;
            System.out.println(indent + "fact(" + n + ") = " + n + " * " + smaller + " = " + result);
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("== trace of fact(4) ==");
        factTrace(4, "");

        System.out.println();
        System.out.println("== recursive vs loop ==");
        for (int n = 0; n <= 5; n++) {
            System.out.println(n + "! = " + fact(n) + "  (loop: " + factLoop(n) + ")");
        }

        System.out.println();
        System.out.println("== int overflow ==");
        System.out.println("12! int  = " + factInt(12));
        System.out.println("13! int  = " + factInt(13) + "   <- wrong, overflow");
        System.out.println("13! long = " + fact(13));
        System.out.println("20! long = " + fact(20));
        System.out.println("21! long = " + fact(21) + "   <- long overflows too");
    }
}
