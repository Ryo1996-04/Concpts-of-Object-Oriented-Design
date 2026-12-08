import java.util.Arrays;

/** p.29-31: Fibonacci. The two-call recursive version repeats work; loop and memo versions do not. */
public class Fibonacci {

    private static int calls = 0;
    private static int[] computed = new int[100];

    /** p.30: if n <= 1 return 1, else F(n-1) + F(n-2). Uses F0 = F1 = 1 like p.31 (b). */
    public static long fib(int n) {
        calls++;
        computed[n]++;
        if (n <= 1) {
            return 1;
        }
        return fib(n - 1) + fib(n - 2);
    }

    /** Loop: each value computed once. */
    public static long fibLoop(int n) {
        long previous = 1;  // F0
        long current = 1;   // F1
        for (int i = 2; i <= n; i++) {
            long next = previous + current;
            previous = current;
            current = next;
        }
        return current;
    }

    /** Recursion + memo: remember answers already computed. */
    public static long fibMemo(int n, long[] memo) {
        calls++;
        if (n <= 1) {
            return 1;
        }
        if (memo[n] != 0) {
            return memo[n];
        }
        memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
        return memo[n];
    }

    public static void main(String[] args) {
        System.out.print("F0..F10: ");
        for (int n = 0; n <= 10; n++) {
            System.out.print(fibLoop(n) + " ");
        }
        System.out.println();

        System.out.println();
        System.out.println("== p.31: how many times each F(k) is computed inside fib(6) ==");
        calls = 0;
        Arrays.fill(computed, 0);
        long f6 = fib(6);
        for (int k = 6; k >= 0; k--) {
            System.out.println("F" + k + " computed " + computed[k] + " time(s)");
        }
        System.out.println("fib(6) = " + f6 + ", total calls = " + calls);

        System.out.println();
        System.out.println("== total calls ==");
        int[] ns = {10, 20, 30, 40};
        for (int n : ns) {
            calls = 0;
            long t0 = System.nanoTime();
            long r = fib(n);
            long ms = (System.nanoTime() - t0) / 1_000_000;
            int slowCalls = calls;
            calls = 0;
            long m = fibMemo(n, new long[n + 1]);
            System.out.printf("n=%d  fib=%d  two-call recursion: %,d calls (%d ms)   memo: %d calls, same? %b%n",
                    n, r, slowCalls, ms, calls, r == m);
        }
    }
}
