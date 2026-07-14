import java.util.Scanner;

public class NextVsNextLine {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = scanner.next();
        System.out.print("Enter a full line: ");
        String line = scanner.nextLine();
        System.out.println("Word: " + word);
        System.out.println("Line: " + line);
        scanner.close();
    }
}
