import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * The three examples from p.3: cards in your hand, your favorite songs,
 * the members of a sports team. Each one picks the collection type
 * whose rules match the real-world thing.
 */
public class CollectionExamples {

    public static void main(String[] args) {
        cardsInHand();
        favoriteSongs();
        sportsTeam();
    }

    // Cards: order matters (you arrange them), the same rank can show up twice -> List
    private static void cardsInHand() {
        System.out.println("== Cards in your hand (List) ==");
        List<String> hand = new ArrayList<>();
        Collections.addAll(hand, "7", "K", "2", "A", "7");
        System.out.println("hand:            " + hand);
        System.out.println("first card:      " + hand.get(0));   // index starts at 0

        Collections.sort(hand);
        System.out.println("sorted:          " + hand);
        Collections.reverse(hand);
        System.out.println("reversed:        " + hand);
        Collections.shuffle(hand, new Random(6200)); // fixed seed: same output every run
        System.out.println("shuffled:        " + hand);

        System.out.println("how many 7s:     " + Collections.frequency(hand, "7"));
        System.out.println("min / max:       " + Collections.min(hand) + " / " + Collections.max(hand));
        System.out.println();
    }

    // Songs: a playlist may repeat a song (List); the library keeps each song once (Set)
    private static void favoriteSongs() {
        System.out.println("== Favorite songs (List vs Set) ==");
        List<String> playlist = new ArrayList<>(
                List.of("Clair de Lune", "Yesterday", "Clair de Lune", "Imagine"));
        Set<String> library = new TreeSet<>(playlist); // TreeSet: sorted, no duplicates

        System.out.println("playlist size " + playlist.size() + ": " + playlist);
        System.out.println("library  size " + library.size() + ": " + library);
        System.out.println("library.add(\"Imagine\") again -> " + library.add("Imagine"));
        System.out.println();
    }

    // Team members: nobody is on the roster twice (Set); jersey number -> player (Map)
    private static void sportsTeam() {
        System.out.println("== Sports team (Set and Map) ==");
        Set<String> roster = new HashSet<>();
        System.out.println("add Ann  -> " + roster.add("Ann"));
        System.out.println("add Ben  -> " + roster.add("Ben"));
        System.out.println("add Ann  -> " + roster.add("Ann") + "  (already on the team)");
        System.out.println("roster size: " + roster.size());
        System.out.println("contains Ben? " + roster.contains("Ben"));

        Map<Integer, String> jerseys = new TreeMap<>();
        jerseys.put(23, "Ann");
        jerseys.put(7, "Ben");
        System.out.println("jerseys: " + jerseys);
        System.out.println("who wears 23? " + jerseys.get(23));

        Set<String> otherTeam = Set.of("Cara", "Dan");
        System.out.println("no shared players? " + Collections.disjoint(roster, otherTeam));
    }
}
