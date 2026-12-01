import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Search_sorted_students_roll_no {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> rolls = new ArrayList<Integer>();
        for (int i = 0; i < n; i++) {
            rolls.add(sc.nextInt());
        }
        int target = sc.nextInt();
        // TODO: binarySearch; print whether result is >= 0
        int result = Collections.binarySearch(rolls, target);
        System.out.println(result >= 0);

    }
}
