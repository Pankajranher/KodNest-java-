import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Print_studet_marks_by_sorted_with_treeMap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        TreeMap<Integer, Integer> marks = new TreeMap<Integer, Integer>();

        for (int i = 0; i < n; i++) {
            marks.put(sc.nextInt(), sc.nextInt());
        }

        for (Map.Entry<Integer, Integer> entry : marks.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }
}
