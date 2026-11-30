import java.util.*;

class Itrpgm2 {
    public static void main(String[] args) {
        ArrayList al = new ArrayList();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);
        al.add(60);

        System.out.println(al);

        ListIterator lit = al.listIterator();

        while (lit.hasNext()) {
            System.out.println(lit.next() + " ");
        }
        System.out.println();
        System.out.println("Backword......");
        while (lit.hasPrevious()) {
            System.out.println(lit.previous());

        }

    }
}
