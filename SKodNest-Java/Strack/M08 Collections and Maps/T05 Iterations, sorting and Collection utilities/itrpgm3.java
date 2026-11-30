import java.util.*;

class itrpgm3 {
    public static void main(String[] args) {
        ArrayList al = new ArrayList();
        al.add(50);
        al.add(10);
        al.add(30);
        al.add(40);
        al.add(20);

        System.out.println("Before sorting.......");
        System.out.println(al);

        System.out.println("After sorting.......");
        System.out.println(al);

        System.out.println(Collections.max(al));
        System.out.println(Collections.min(al));

        ArrayList al2 = new ArrayList<>();
        al2.add("Zoomi");
        al2.add("Anu");
        al2.add("Banu");
        al2.add("Raja");
        al2.add("Yuva");
        System.out.println(al2);
        Collections.sort(al2);

        System.out.println("After sorting.....");
        System.out.println(al2);

    }
}
