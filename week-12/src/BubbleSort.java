import java.util.Arrays;

/** Bubble sort (listed on sorting deck p.3, compared with selection sort in class): swap neighbours that are out of order. */
public class BubbleSort {

    private static int comparisons;
    private static int swaps;

    /** Each pass bubbles the largest remaining value to the end. Stops early if a pass makes no swap. */
    public static <T extends Comparable<? super T>> void bubbleSort(T[] a, boolean trace) {
        comparisons = 0;
        swaps = 0;
        for (int pass = 1; pass < a.length; pass++) {
            boolean swapped = false;
            for (int i = 0; i < a.length - pass; i++) {     // the last (pass - 1) entries are already in place
                comparisons++;
                if (a[i].compareTo(a[i + 1]) > 0) {          // neighbours out of order -> swap
                    T temp = a[i];
                    a[i] = a[i + 1];
                    a[i + 1] = temp;
                    swaps++;
                    swapped = true;
                }
            }
            if (trace) {
                System.out.printf("pass %d: %s   (a[%d..] in final place)%n", pass, Arrays.toString(a), a.length - pass);
            }
            if (!swapped) {
                if (trace) System.out.println("no swap in this pass -> already sorted, stop");
                break;
            }
        }
    }

    /** Selection sort, only counting comparisons and swaps, for the comparison table. */
    public static <T extends Comparable<? super T>> void selectionSortCount(T[] a) {
        comparisons = 0;
        swaps = 0;
        for (int index = 0; index < a.length - 1; index++) {
            int smallest = index;
            for (int scan = index + 1; scan < a.length; scan++) {
                comparisons++;
                if (a[scan].compareTo(a[smallest]) < 0) smallest = scan;
            }
            if (smallest != index) {
                T temp = a[index];
                a[index] = a[smallest];
                a[smallest] = temp;
                swaps++;
            }
        }
    }

    private static void compare(String label, Integer[] data) {
        Integer[] b = data.clone();
        bubbleSort(b, false);
        int bc = comparisons, bs = swaps;
        Integer[] s = data.clone();
        selectionSortCount(s);
        System.out.printf("%-22s bubble: %2d comparisons, %2d swaps   selection: %2d comparisons, %2d swaps%n",
                label, bc, bs, comparisons, swaps);
    }

    public static void main(String[] args) {
        Integer[] p6 = {15, 2, 10, 8, 5};
        System.out.println("== bubble sort " + Arrays.toString(p6) + " ==");
        bubbleSort(p6, true);

        Integer[] p9 = {9, 6, 2, 8, 4, 7, 5, 3, 1};
        System.out.println();
        System.out.println("== bubble sort " + Arrays.toString(p9) + " ==");
        bubbleSort(p9, true);

        Integer[] sorted = {1, 2, 3, 4, 5};
        System.out.println();
        System.out.println("== bubble sort already sorted " + Arrays.toString(sorted) + " ==");
        bubbleSort(sorted, true);

        System.out.println();
        System.out.println("== bubble vs selection (n = 5 / 9) ==");
        compare("[15, 2, 10, 8, 5]", new Integer[]{15, 2, 10, 8, 5});
        compare("p.9 array", new Integer[]{9, 6, 2, 8, 4, 7, 5, 3, 1});
        compare("already sorted 1..5", new Integer[]{1, 2, 3, 4, 5});
        compare("reversed 5..1", new Integer[]{5, 4, 3, 2, 1});
    }
}
