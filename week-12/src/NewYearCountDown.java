/** Class example: New Year countdown. countDown is the p.6 code; the countdown ends with "Happy New Year!". */
public class NewYearCountDown {

    /** p.6 code, typed out. */
    public static void countDown(int integer)
    {
        if (integer == 1)
            System.out.println(integer);
        else
        {
            System.out.println(integer);
            countDown(integer - 1);
        } // end if
    } // end countDown

    public static void main(String[] args) {
        countDown(10);
        System.out.println("Happy New Year!");
    }
}
