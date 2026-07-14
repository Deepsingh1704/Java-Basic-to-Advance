import java.util.Scanner;

public class ScannerBasics {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a value: ");
        String value = scanner.next();
        System.out.println("You entered: " + value);
        scanner.close();
    }
}
