public class FourMethodTypes {
    public static void methodOne() {
        System.out.println("No parameters, no return");
    }

    public static int methodTwo() {
        return 10;
    }

    public static void methodThree(int x) {
        System.out.println("Parameter: " + x);
    }

    public static int methodFour(int x, int y) {
        return x + y;
    }

    public static void main(String[] args) {
        methodOne();
        System.out.println(methodTwo());
        methodThree(5);
        System.out.println(methodFour(2, 3));
    }
}
