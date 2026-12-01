import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Binary_suffle {
    public static void main(String[] args) {
        ArrayList al = new ArrayList<>();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);
        System.out.println("Without suffle.......");
        System.out.println(al);
        System.out.println("Suffle.......");
        Collections.shuffle(al);
        System.out.println(al);
    }

}