import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Swap {
    public static void main(String[] args) {
        ArrayList al = new ArrayList<>();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);
        System.out.println("Without Swap.......");
        System.out.println(al);
        System.out.println("After Swap.......");
        Collections.swap(al, 0, 2);
        System.out.println(al);
    }

}
