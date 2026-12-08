/** p.15-16: display an array recursively using the first, the last, or the middle element. */
public class DisplayArray {

    /** p.15 first element: print array[first], then the rest. */
    public static void displayFirst(int[] array, int first, int last) {
        System.out.print(array[first] + " ");
        if (first < last) {
            displayFirst(array, first + 1, last);
        }
    }

    /** p.15 last element: print everything before last, then array[last]. Base case is first > last (do nothing). */
    public static void displayLast(int[] array, int first, int last) {
        if (first <= last) {
            displayLast(array, first, last - 1);
            System.out.print(array[last] + " ");
        }
    }

    /** p.16 middle element: split into two halves. */
    public static void displayMiddle(int[] array, int first, int last) {
        if (first == last) {
            System.out.print(array[first] + " ");
        } else {
            int mid = (first + last) / 2;
            displayMiddle(array, first, mid);
            displayMiddle(array, mid + 1, last);
        }
    }

    /** Reverse order: swap the two lines of displayLast's idea (print first, recurse on the front part). */
    public static void displayBackward(int[] array, int first, int last) {
        if (first <= last) {
            System.out.print(array[last] + " ");
            displayBackward(array, first, last - 1);
        }
    }

    /** Recursive sum of an array, same "first element + the rest" idea. */
    public static int sum(int[] array, int first) {
        if (first == array.length) {
            return 0;
        }
        return array[first] + sum(array, first + 1);
    }

    public static void main(String[] args) {
        int[] a = {2, 4, 6, 8, 10};
        int last = a.length - 1;

        System.out.print("first element : ");
        displayFirst(a, 0, last);
        System.out.println();
        System.out.print("last element  : ");
        displayLast(a, 0, last);
        System.out.println();
        System.out.print("middle element: ");
        displayMiddle(a, 0, last);
        System.out.println();
        System.out.print("backward      : ");
        displayBackward(a, 0, last);
        System.out.println();
        System.out.println("sum           : " + sum(a, 0));

        System.out.println();
        System.out.println("== empty array (first = 0, last = -1) ==");
        int[] empty = {};
        System.out.print("last element  : ");
        displayLast(empty, 0, -1);
        System.out.println("(prints nothing, OK)");
        try {
            displayFirst(empty, 0, -1);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("first element : ArrayIndexOutOfBoundsException");
        }
        try {
            displayMiddle(empty, 0, -1);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("middle element: ArrayIndexOutOfBoundsException (mid = (0 + -1) / 2 = " + (0 + -1) / 2 + ")");
        }
    }
}
