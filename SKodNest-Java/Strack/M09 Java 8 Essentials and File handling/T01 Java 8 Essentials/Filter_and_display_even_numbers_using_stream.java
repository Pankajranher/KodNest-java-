import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Filter_and_display_even_numbers_using_stream {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Integer> numbers = new ArrayList<Integer>();
        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());

            // TODO: create a stream from numbers
            numbers.stream()
                    // TODO: filter values where number % 2 == 0
                    .filter(number -> number % 2 == 0)
                    // TODO: print each selected value on its own line
                    .forEach(number -> System.out.println(number));

        }
    }
}