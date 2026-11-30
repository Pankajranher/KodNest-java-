import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Remove_one_unwanted_name_with_iterator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<String>();
        for (int i = 0; i < 3; i++) {
            names.add(sc.next());

            String target = sc.next();
            Iterator<String> it = names.iterator();
            // TODO: traverse using it
            while (it.hasNext()) {
                String name = it.next();
                // TODO: remove the matching name with it. remove()
                if (name.equals(target))
                    it.remove();
            }
        }
        // TODO: print names
        System.out.println(names);

    }
}