abstract class Program {
    abstract void disp1();

    abstract void disp2();

}

public class Abstract_impl_in_main {
    public static void main(String[] args) {
        Program p = new Program() {
            void disp1() {
                System.out.println("Inside the display");
            }

            void disp2() {
                System.out.println("Inside the disp 2");
            }
        };
        p.disp1();
        p.disp2();

    }
}
