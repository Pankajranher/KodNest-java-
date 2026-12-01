import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class DescendingOrder implements Comparator<Integer> {
    public int compare(Integer a, Integer b) {
        // Sort in descending order
        return b.compareTo(a);
    }
}

public class Sort_three_integers_in_descending_using_comparatable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(sc.nextInt());
        numbers.add(sc.nextInt());
        numbers.add(sc.nextInt());

        // Sort using DescendingOrder comparator
        Collections.sort(numbers, new DescendingOrder());

        // Print the sorted list
        System.out.println(numbers);

        sc.close();
    }
}
