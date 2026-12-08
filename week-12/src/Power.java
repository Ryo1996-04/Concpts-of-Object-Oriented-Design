/** p.17: x^n recursively. Simple version (n multiplications) vs halving version (about log2 n multiplications). */
public class Power {

    private static int multiplications = 0;

    /** x^n = x * x^(n-1), x^0 = 1. */
    public static long powerSimple(long x, int n) {
        if (n == 0) {
            return 1;
        }
        multiplications++;
        return x * powerSimple(x, n - 1);
    }

    /** p.17: x^n = (x^(n/2))^2 if n even, x * (x^((n-1)/2))^2 if n odd, x^0 = 1. */
    public static long power(long x, int n) {
        if (n == 0) {
            return 1;
        }
        long half = power(x, n / 2);   // for odd n, n / 2 is already (n - 1) / 2 in int division
        multiplications++;
        if (n % 2 == 0) {
            return half * half;
        }
        multiplications++;
        return x * half * half;
    }

    public static void main(String[] args) {
        int[] exps = {0, 1, 5, 10, 32, 62};
        for (int n : exps) {
            multiplications = 0;
            long a = powerSimple(2, n);
            int simpleCount = multiplications;
            multiplications = 0;
            long b = power(2, n);
            System.out.printf("2^%-2d = %-20d simple: %2d mults, halving: %2d mults, same? %b%n",
                    n, b, simpleCount, multiplications, a == b);
        }
        System.out.println("3^4 = " + power(3, 4) + ", 5^3 = " + power(5, 3) + ", Math.pow(5, 3) = " + Math.pow(5, 3));
    }
}
