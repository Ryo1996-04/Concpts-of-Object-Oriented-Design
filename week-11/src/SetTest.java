import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/** p.21: remove duplicates by copying a List into a Set. Adds main and a TreeSet comparison. */
public class SetTest {

    private static final String[] colors = { "red", "white", "blue",
            "green", "gray", "orange", "tan", "white", "cyan",
            "peach", "gray", "orange" };

    public SetTest() {
        List<String> list = Arrays.asList(colors);
        System.out.printf("ArrayList: %s%n", list);
        printNonDuplicates(list);
    }

    private void printNonDuplicates(Collection<String> collection) {
        Set<String> set = new HashSet<>(collection);

        System.out.println("\nNonduplicates are: ");
        for (String s : set) {
            System.out.printf("%s ", s);
        }
        System.out.println();

        System.out.println("\nTreeSet (sorted): " + new TreeSet<>(collection));
        System.out.println("sizes: list " + collection.size() + ", set " + set.size());
    }

    public static void main(String[] args) {
        new SetTest();
    }
}
