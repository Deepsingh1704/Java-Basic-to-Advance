import java.util.Scanner;

public class InputInt {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();
        System.out.println("Entered integer: " + number);
        scanner.close();
    }
}
