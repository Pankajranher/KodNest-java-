import java.util.HashMap;
import java.util. Scanner;
public class ook_up_a_name_from_two_registration {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System. in);
        HashMap<Integer, String> students = new HashMap<Integer, String>();
        // TODO: read two roll/name pairs and put them in students
        for (int i = 0; i < 2; i++) {
            int roll = sc.nextInt();
            String name = sc.next();
            students.put (roll, name);
        }
        int target = sc.nextInt();
        // TODO: print name if present, otherwise NOT FOUND
        if(students.containsKey(target)){
            System. out .println(students. get (target) );
        } else {
            System.out.println("NOT FOUND");
        }
    }
}