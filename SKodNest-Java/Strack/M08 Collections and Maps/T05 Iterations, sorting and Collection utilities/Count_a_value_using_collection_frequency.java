import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Count_a_value_using_collection_frequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> values = new ArrayList<Integer>();
        values.add(sc.nextInt());
        values.add(sc.nextInt());
        values.add(sc.nextInt());
        int target = sc.nextInt();
        // TODO: print the frequency of target
        System.out.println(Collections.frequency(values, target));
    }
}