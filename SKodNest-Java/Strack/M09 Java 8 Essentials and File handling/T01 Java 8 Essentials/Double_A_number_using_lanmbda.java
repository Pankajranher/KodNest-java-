
import java.util.Scanner;

@FunctionalInterface
interface NumberOperation {
    int apply(int number);
}

public class Double_A_number_using_lanmbda {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // Lambda that doubles the number
        NumberOperation operation = number -> number * 2;

        // Call apply(n) and print the result
        System.out.println(operation.apply(n));

        sc.close();
    }
}
