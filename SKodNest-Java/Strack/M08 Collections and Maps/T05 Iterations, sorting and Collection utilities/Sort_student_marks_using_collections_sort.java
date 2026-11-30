import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class Sort_student_marks_using_collections_sort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> marks = new ArrayList<Integer>();
        for (int i = 0; i < n; i++) {
            marks.add(sc.nextInt());

            // TODO: sort the list
            Collections.sort(marks);
            // TODO: print the entire list
            System.out.println(marks);

        }

    }

}