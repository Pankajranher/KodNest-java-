import java.util.HashMap;
import java.util.Scanner;

public class Update_a_students_marks_by_roll_no {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, Integer> marks = new HashMap<Integer, Integer>();
        for (int i = 0; i < 2; i++) {
            int roll = sc.nextInt();
            int mark = sc.nextInt();
            marks.put(roll, mark);

            int target = sc.nextInt();
            int revised = sc.nextInt();
            // TODO: update target mark, print get(target), then print size
            marks.put(target, revised);
            System.out.println(marks.get(target));
            System.out.println(marks.size());
        }
    }
}