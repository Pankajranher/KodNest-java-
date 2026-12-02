import java.util.HashMap;
import java.util.Scanner;

public class Count_a_target_charecter_with_hashMap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String word = sc.next();
        char target = sc.next().charAt(0);
        HashMap<Character, Integer> counts = new HashMap<Character, Integer>();

        for (char c : word.toCharArray()) {
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }

        System.out.println(counts.getOrDefault(target, 0));
    }
}
