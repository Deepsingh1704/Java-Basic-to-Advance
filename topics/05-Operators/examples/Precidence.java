public class PrecedenceDemo {
    public static void main(String[] args) {
        System.out.println("10 + 20 * 3 = " + (10 + 20 * 3));
        System.out.println("(10 + 20) * 3 = " + ((10 + 20) * 3));

        System.out.println("20 % 3 * 2 = " + (20 % 3 * 2));
        System.out.println("20 / 5 * 2 = " + (20 / 5 * 2));
    }
}