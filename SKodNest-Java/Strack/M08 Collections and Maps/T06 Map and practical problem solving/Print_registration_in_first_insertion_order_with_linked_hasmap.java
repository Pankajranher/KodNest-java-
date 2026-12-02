import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Print_registration_in_first_insertion_order_with_linked_hasmap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        LinkedHashMap<Integer, String> students = new LinkedHashMap<Integer, String>();
        // TODO: read n ID/name pairs using put
        for (int i = 0; i < n; i++) {
            students.put(sc.nextInt(), sc.next());
        }
        // TODO: loop over entrySet and print each key + space + value
        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }
}