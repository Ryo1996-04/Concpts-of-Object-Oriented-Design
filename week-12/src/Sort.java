/** Class demo (2026-12-01): generic selection sort written in class, with its test data in main. */
public class Sort {
    public static <T extends Comparable<T>> void selectSort(T[] data)
    {
        for (int i = 0; i < data.length - 1; i++)
        {
            T min = data[i];
            int minIndex = i;
            for (int k = i + 1; k < data.length; k++)
            {
                if (min.compareTo(data[k]) > 0)
                {
                    min = data[k];
                    minIndex = k;
                }
            }
            T temp = data[i];
            data[i] = min;
            data[minIndex] = temp;
        }
    }

    public static void main(String[] args)
    {
        Integer array[] = {-9, 99, 25, 74, -99, 0, 25, 88};
        selectSort(array);
        for (int i = 0; i < array.length; i++)
            System.out.print((array[i] + " "));
    }
}
