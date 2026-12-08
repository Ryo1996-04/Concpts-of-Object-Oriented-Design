import java.util.Arrays;

/** Sorting deck p.21-30: merge sort (divide in half, sort each half, merge). Prints each merge step. */
public class MergeSort {

    private static int step = 0;

    /** p.29 public entry point. */
    public static <T extends Comparable<? super T>> void mergeSort(T[] a) {
        @SuppressWarnings("unchecked")
        T[] tmp = (T[]) new Comparable<?>[a.length];
        mergeSort(a, tmp, 0, a.length - 1);
    }

    /** p.29 recursive part. The slide leaves out <T ...> on the private methods, which does not compile. */
    private static <T extends Comparable<? super T>> void mergeSort(T[] a, T[] tmp, int left, int right) {
        if (left < right) {
            int center = (left + right) / 2;
            mergeSort(a, tmp, left, center);
            mergeSort(a, tmp, center + 1, right);
            merge(a, tmp, left, center + 1, right);
        }
    }

    /** p.30: merge sorted a[left..right-1] and a[right..rightEnd] through tmp, then copy back. */
    private static <T extends Comparable<? super T>> void merge(T[] a, T[] tmp, int left, int right, int rightEnd) {
        int start = left;
        String leftPart = Arrays.toString(Arrays.copyOfRange(a, left, right));
        String rightPart = Arrays.toString(Arrays.copyOfRange(a, right, rightEnd + 1));
        int leftEnd = right - 1;
        int k = left;
        int num = rightEnd - left + 1;
        while (left <= leftEnd && right <= rightEnd) {
            if (a[left].compareTo(a[right]) <= 0)
                tmp[k++] = a[left++];
            else
                tmp[k++] = a[right++];
        }
        while (left <= leftEnd)          // copy rest of first half
            tmp[k++] = a[left++];
        while (right <= rightEnd)        // copy rest of right half
            tmp[k++] = a[right++];
        for (int i = 0; i < num; i++, rightEnd--)   // copy tmp back
            a[rightEnd] = tmp[rightEnd];
        step++;
        System.out.printf("merge %d: %s + %s -> %s%n", step, leftPart, rightPart,
                Arrays.toString(Arrays.copyOfRange(a, start, start + num)));
    }

    public static void main(String[] args) {
        Integer[] p27 = {7, 5, 9, 3, 6, 0, 2, 4};
        System.out.println("== p.27: " + Arrays.toString(p27) + " ==");
        step = 0;
        mergeSort(p27);
        System.out.println("result: " + Arrays.toString(p27));

        Integer[] p28 = {9, 6, 2, 4, 8, 7, 5, 3};
        System.out.println();
        System.out.println("== p.28 exercise: " + Arrays.toString(p28) + " ==");
        step = 0;
        mergeSort(p28);
        System.out.println("result: " + Arrays.toString(p28));
    }
}
