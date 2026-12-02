import java.util.HashMap;
import java.util.Scanner;

public class Count_one_word_along_three_responses {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, Integer> counts = new HashMap<String, Integer>();

        for (int i = 0; i < 3; i++) {
            String word = sc.next();
            counts.put(word, counts.getOrDefault(word, 0) + 1);
        }

        String target = sc.next();

        System.out.println(counts.getOrDefault(target, 0));
    }
}
