import java.util.Arrays;

/** Sorting deck p.13-20: insertion sort. Sorted part on the left grows by one each pass. */
public class InsertionSort {

    /** p.20 version: sorts a[start..end-1] (end is exclusive). */
    public static <T extends Comparable<? super T>> void insertionSort(T[] a, int start, int end, boolean trace) {
        for (int index = start + 1; index < end; index++) {
            T next = a[index];            // the slide calls this "min"; it is the next entry to insert
            int position = index;
            while (position > start && next.compareTo(a[position - 1]) < 0) {
                a[position] = a[position - 1];   // shift larger values to the right
                position--;
            }
            a[position] = next;
            if (trace) {
                System.out.printf("pass %d: insert %s at index %d -> %s   sorted part: a[0..%d]%n",
                        index, next, position, Arrays.toString(a), index);
            }
        }
    }

    public static void main(String[] args) {
        Integer[] p16 = {5, 15, 2, 10, 8};
        System.out.println("== p.16: " + Arrays.toString(p16) + " ==");
        insertionSort(p16, 0, p16.length, true);

        Integer[] p17 = {8, 2, 6, 4, 9, 7, 1};
        System.out.println();
        System.out.println("== p.17: " + Arrays.toString(p17) + " ==");
        insertionSort(p17, 0, p17.length, true);

        Integer[] p19 = {9, 6, 2, 4, 8, 7, 5, 3, 1};
        System.out.println();
        System.out.println("== p.19 exercise: " + Arrays.toString(p19) + " ==");
        insertionSort(p19, 0, p19.length, true);
    }
}
