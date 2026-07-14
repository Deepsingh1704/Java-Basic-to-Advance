public class SwapExample {
    public static void swap(int a, int b) {
        int temp = a;
        a = b;
        b = temp;
        System.out.println("Inside swap: " + a + ", " + b);
    }

    public static void main(String[] args) {
        int x = 10;
        int y = 20;
        swap(x, y);
        System.out.println("Outside swap: " + x + ", " + y);
    }
}
