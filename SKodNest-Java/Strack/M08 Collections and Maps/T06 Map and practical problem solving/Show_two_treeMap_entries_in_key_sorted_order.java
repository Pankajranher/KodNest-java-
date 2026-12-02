import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Show_two_treeMap_entries_in_key_sorted_order {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TreeMap<Integer, String> entries = new TreeMap<Integer, String>();

        for (int i = 0; i < 2; i++) {
            entries.put(sc.nextInt(), sc.next());
        }

        for (Map.Entry<Integer, String> entry : entries.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }
}
