/** Class demo (2026-12-01, design guidelines p.7-8): factorial written recursively (fact) and with a loop (fact2). */
public class RecursiveExample {

    public static long fact(int n) {
        if (n == 1)    // stopping condition first
            return 1;
        else
            return n * fact(n - 1);
    }

    public static long fact2(int n) {
        long f = 1;
        for (int i = 1; i <= n; i++) f *= i;
        return f;
    }

    public static void main(String[] args) {
        System.out.println(fact(10));
        System.out.println(fact2(10));
    }
}
