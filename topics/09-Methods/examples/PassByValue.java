public class PassByValue {
    public static void changeValue(int x) {
        x = 100;
    }

    public static void main(String[] args) {
        int value = 10;
        changeValue(value);
        System.out.println("Value remains: " + value);
    }
}
