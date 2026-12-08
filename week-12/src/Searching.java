import java.util.Arrays;

/** Sorting deck p.31-41: Arrays.sort, sequential search (loop and recursive), binary search (recursive) with a trace. */
public class Searching {

    /** p.33: sequential search with a loop; stops as soon as it is found. */
    public static <T> boolean contains(T[] list, T anEntry) {
        boolean found = false;
        for (int index = 0; !found && (index < list.length); index++) {
            if (anEntry.equals(list[index]))
                found = true;
        }
        return found;
    }

    /** p.36: recursive sequential search of list[first..last]. */
    public static <T> boolean search(T[] list, int first, int last, T desiredItem) {
        boolean found;
        if (first > last)
            found = false;                              // no elements to search
        else if (desiredItem.equals(list[first]))
            found = true;
        else
            found = search(list, first + 1, last, desiredItem);
        return found;
    }

    /** p.41: recursive binary search of a sorted list[first..last]. */
    public static <T extends Comparable<? super T>> boolean binarySearch(T[] list, int first, int last, T desiredItem) {
        boolean found;
        int mid = first + (last - first) / 2;
        if (first > last) {
            System.out.println("  first " + first + " > last " + last + " -> not found");
            found = false;
        } else {
            System.out.println("  look at a[" + mid + "] = " + list[mid] + "  (range " + first + ".." + last + ")");
            if (desiredItem.equals(list[mid]))
                found = true;
            else if (desiredItem.compareTo(list[mid]) < 0)
                found = binarySearch(list, first, mid - 1, desiredItem);
            else
                found = binarySearch(list, mid + 1, last, desiredItem);
        }
        return found;
    }

    public static void main(String[] args) {
        Integer[] unsorted = {9, 5, 8, 4, 7};
        System.out.println("== sequential search in " + Arrays.toString(unsorted) + " ==");
        System.out.println("contains 8? " + contains(unsorted, 8) + ", contains 6? " + contains(unsorted, 6));
        System.out.println("recursive search 8? " + search(unsorted, 0, unsorted.length - 1, 8)
                + ", 6? " + search(unsorted, 0, unsorted.length - 1, 6));

        Integer[] sorted = {2, 4, 5, 7, 8, 10, 12, 15, 18, 21, 24, 26};
        System.out.println();
        System.out.println("== p.39 binary search for 8 in " + Arrays.toString(sorted) + " ==");
        System.out.println("found? " + binarySearch(sorted, 0, sorted.length - 1, 8));
        System.out.println("== binary search for 16 ==");
        System.out.println("found? " + binarySearch(sorted, 0, sorted.length - 1, 16));

        System.out.println();
        System.out.println("== p.31 java.util.Arrays ==");
        int[] nums = {9, 6, 2, 4, 8, 7, 5, 3};
        Arrays.sort(nums);
        System.out.println("Arrays.sort(int[]):    " + Arrays.toString(nums));
        String[] names = {"Jim", "Ann", "Zoe", "Bob"};
        Arrays.sort(names);
        System.out.println("Arrays.sort(String[]): " + Arrays.toString(names));
        int[] part = {9, 6, 2, 4, 8, 7};
        Arrays.sort(part, 1, 4);   // sorts index 1, 2, 3 only (4 is exclusive)
        System.out.println("Arrays.sort(a, 1, 4):  " + Arrays.toString(part));
        System.out.println("Arrays.binarySearch(nums, 7) = " + Arrays.binarySearch(nums, 7)
                + ", (nums, 1) = " + Arrays.binarySearch(nums, 1) + " (negative = not found)");
    }
}
