import java.util.ArrayList;
import java.util.Collections;

class Binary_search {
    public static void main(String[] args) {

        ArrayList<Integer> al = new ArrayList<>();

        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);

        System.out.println(al);

        System.out.println("Binary Search..........");

        int result = Collections.binarySearch(al, 50);

        System.out.println("Element found at index: " + result);
    }
}
