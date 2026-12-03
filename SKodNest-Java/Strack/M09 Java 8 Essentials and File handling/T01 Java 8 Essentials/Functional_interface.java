@FunctionalInterface
interface ProgramInterface {
    void disp1(int a, int b);
}

public class Functional_interface {
    public static void main(String[] args) {
        ProgramInterface p = (a, b) -> {
            {
                System.out.println("Inside disp");
            }
        };
        p.disp1(10, 20);
    }
}
