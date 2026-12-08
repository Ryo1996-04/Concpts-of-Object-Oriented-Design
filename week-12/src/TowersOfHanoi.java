/** p.18-28: Towers of Hanoi. solveTowers from p.26, move list for 3 disks (p.22), m(n) = 2^n - 1 (p.27). */
public class TowersOfHanoi {

    private static int moves = 0;

    /** p.26: move numberOfDisks from startPole to endPole, using tempPole as the spare. */
    public static void solveTowers(int numberOfDisks, int startPole, int tempPole, int endPole, boolean print) {
        if (numberOfDisks == 1) {
            move(1, startPole, endPole, print);
        } else {
            solveTowers(numberOfDisks - 1, startPole, endPole, tempPole, print); // n-1 disks out of the way
            move(numberOfDisks, startPole, endPole, print);                     // bottom disk to the end pole
            solveTowers(numberOfDisks - 1, tempPole, startPole, endPole, print); // n-1 disks back on top
        }
    }

    private static void move(int disk, int from, int to, boolean print) {
        moves++;
        if (print) {
            System.out.println("  move " + moves + ": disk " + disk + " from pole " + from + " to pole " + to);
        }
    }

    public static void main(String[] args) {
        System.out.println("== 3 disks, pole 1 -> pole 3 ==");
        solveTowers(3, 1, 2, 3, true);

        System.out.println();
        System.out.println("== number of moves ==");
        for (int n = 1; n <= 10; n++) {
            moves = 0;
            solveTowers(n, 1, 2, 3, false);
            System.out.println("m(" + n + ") = " + moves + "   2^" + n + " - 1 = " + ((1 << n) - 1));
        }
        System.out.println("64 disks: 2^64 - 1 = 18446744073709551615 moves (does not fit in long)");
    }
}
