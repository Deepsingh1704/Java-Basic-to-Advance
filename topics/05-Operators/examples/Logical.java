public class LogicalOperators {
    public static void main(String[] args) {
        int age = 20;
        boolean hasId = true;
        boolean hasCash = false;

        System.out.println("AND: " + (age >= 18 && hasId));
        System.out.println("OR: " + (hasCash || hasId));
        System.out.println("NOT: " + (!hasId));
    }
}