import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Remove_cancelled_bookings_using_iterator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<String> statuses = new ArrayList<String>();
        for (int i = 0; i < n; i++) {
            statuses.add(sc.next());
        }
        Iterator<String> it = statuses.iterator();
        // TODO: use hasNext and next to traverse
        while (it.hasNext()) {
            String status = it.next();

            // TODO: remove CANCELLED using it. remove()
            if (status.equals("CANCELLED")) {
                it.remove();
            }
        }
        // TODO: print statuses
        System.out.println(statuses);
    }
}