import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Sort_exacetly_three_integer_score {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> scores = new ArrayList<Integer>();
        // TODO: add three integer scores
        for (int i = 0; i < 3; i++) {
            scores.add(sc.nextInt());
        }
        // TODO: sort and print scores
        Collections.sort(scores);
        System.out.print(scores);

    }

}