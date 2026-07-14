public class LogicalOperators {
    public static void main(String[] args) {
        boolean hasID = true;
        boolean isAdult = true;
        System.out.println("Can enter: " + (hasID && isAdult));
        System.out.println("Can vote or enter: " + (hasID || isAdult));
        System.out.println("Not adult: " + (!isAdult));
    }
}
