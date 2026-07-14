public class CallStackDemo {
    public static void firstMethod() {
        secondMethod();
    }

    public static void secondMethod() {
        System.out.println("Inside second method");
    }

    public static void main(String[] args) {
        firstMethod();
    }
}
