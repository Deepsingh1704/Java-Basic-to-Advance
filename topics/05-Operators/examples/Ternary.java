public class TernaryOperator {
    public static void main(String[] args) {
        int age = 18;

        String result = age >= 18 ? "Adult" : "Minor";
        System.out.println(result);

        int a = 10;
        int b = 20;

        int max = a > b ? a : b;
        System.out.println("Maximum: " + max);
    }
}