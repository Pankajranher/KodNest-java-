import java. util. HashMap;
import java. util.Scanner;
public class Find_the_student_by_roll_no {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HashMap<Integer, String> students = new HashMap<Integer, String>();
        // TODO: read n roll/name pairs using put
        for(int i = 0; i < n; i++) {
            int roll = sc.nextInt();
            String name = sc. next();
            students. put (roll, name);
        }
        int target = sc.nextInt();
        // TODO: print the stored name or NOT FOUND
        if(students.containsKey(target)) {
            System. out. println (students. get (target) );
        }
        else {
            System. out.println("NOT FOUND");

        }
    }

}