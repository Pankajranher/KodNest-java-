import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Reverse_three_names_without_sorting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<String>();
        // TODO: add three names
        for (int i = 0; i < 3; i++) {
            names.add(sc.next());
        }
        // TODO: reverse the list and print it
        Collections.reverse(names);
        System.out.println(names);
    }
}