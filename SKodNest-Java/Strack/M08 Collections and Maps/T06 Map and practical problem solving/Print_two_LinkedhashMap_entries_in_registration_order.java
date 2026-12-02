import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

class Print_two_LinkedhashMap_entries_in_registration_order {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedHashMap<Integer, String> students = new LinkedHashMap<Integer, String>();
        // TODO: put two roll/name pairs
        for (int i = 0; i < 2; i++) {
            students.put(sc.nextInt(), sc.next());
        }
        // TODO: print entrySet in insertion order
        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }
}