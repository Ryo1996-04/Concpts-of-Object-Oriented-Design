import java.util.Arrays;

/** Sorting deck p.5-12: selection sort, iterative and recursive, with a pass-by-pass trace. */
public class SelectionSort {

    /** p.10: each pass finds the smallest of a[index..] and swaps it into a[index]. */
    public static <T extends Comparable<? super T>> void selectionSort(T[] a, boolean trace) {
        for (int index = 0; index < a.length - 1; index++) {
            int indexOfNextSmallest = index;
            T min = a[indexOfNextSmallest];
            for (int scan = index + 1; scan < a.length; scan++) {
                if (a[scan].compareTo(min) < 0) {
                    indexOfNextSmallest = scan;
                    min = a[scan];
                }
            }
            T temp = a[index];
            a[index] = a[indexOfNextSmallest];
            a[indexOfNextSmallest] = temp;
            if (trace) {
                System.out.printf("pass %d: min = %s at index %d, swap with a[%d] -> %s%n",
                        index + 1, min, indexOfNextSmallest, index, Arrays.toString(a));
            }
        }
    }

    /** p.11-12: recursive version. Sorts a[first..last]; base case first >= last does nothing. */
    public static <T extends Comparable<? super T>> void selectionSort(T[] a, int first, int last) {
        if (first < last) {
            int indexOfNextSmallest = first;
            T min = a[first];
            for (int scan = first + 1; scan <= last; scan++) {   // slide has scan < a.length
                if (a[scan].compareTo(min) < 0) {
                    indexOfNextSmallest = scan;
                    min = a[scan];
                }
            }
            T temp = a[first];
            a[first] = a[indexOfNextSmallest];
            a[indexOfNextSmallest] = temp;
            selectionSort(a, first + 1, last);                    // slide has "frist"
        }
    }

    public static void main(String[] args) {
        Integer[] p6 = {15, 2, 10, 8, 5};
        System.out.println("== p.6-7: " + Arrays.toString(p6) + " ==");
        selectionSort(p6, true);

        Integer[] p9 = {9, 6, 2, 8, 4, 7, 5, 3, 1};
        System.out.println();
        System.out.println("== p.9 exercise: " + Arrays.toString(p9) + " ==");
        selectionSort(p9, true);

        String[] names = {"Jim", "Ann", "Zoe", "Bob"};
        selectionSort(names, 0, names.length - 1);
        System.out.println();
        System.out.println("recursive, Strings: " + Arrays.toString(names));
    }
}
