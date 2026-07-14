public class OperatorPrecedence {
    public static void main(String[] args) {
        int result = 10 + 5 * 2;
        System.out.println("Result: " + result);
        int resultWithParentheses = (10 + 5) * 2;
        System.out.println("Result with parentheses: " + resultWithParentheses);
    }
}
