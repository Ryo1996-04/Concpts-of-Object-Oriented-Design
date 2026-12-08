// Class demo CollectionsExample.java (Week 11, 2026-11-24), parts 1 and 2 as shown in the lecture.
// The lecture version starts with `package week11;`; it is left out here so this
// file compiles with the other week-11 examples.
// Part 2: max(in) and binarySearch(in, 2) are inferred from the lecture console output (5, 3, -9, 1).
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class CollectionsExample {
	public static void main (String[] args) {
		Integer ar1[] = {1,2,3,3,3,5,5,5};
		String ar2[] = {"John", "Adam", "Abrham", "Lincoln", "Barak", "Obama", "Mohammad", "Ali"};
		List<Integer> in = Arrays.asList(ar1);
		List<String> in2 = Arrays.asList(ar2);

		System.out.println(in);
		System.out.println(in2);
		Collections.sort(in2);
		System.out.println(in2);

		// Part 2
		Collections.shuffle(in2);
		System.out.println(in2);
		System.out.println(Collections.max(in));
		System.out.println(Collections.frequency(in,5));
		System.out.println(Collections.binarySearch(in, 9));
		System.out.println(Collections.binarySearch(in, 2));
	}

}
