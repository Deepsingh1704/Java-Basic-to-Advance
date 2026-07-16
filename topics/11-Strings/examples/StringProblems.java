public class StringProblems {
    public static void main(String[] args) {
        String text = "Java Programming";

        // Reverse String
        String reversed = new StringBuilder(text).reverse().toString();
        System.out.println(reversed);

        // Palindrome
        String word = "madam";
        boolean isPalindrome = new StringBuilder(word).reverse().toString().equals(word);
        System.out.println(isPalindrome);

        // Count vowels
        int vowels = 0;
        for (char ch : word.toCharArray()) {
            if ("aeiou".indexOf(ch) != -1) vowels++;
        }
        System.out.println(vowels);

        // Count words
        String sentence = "Java is fun";
        String[] words = sentence.split(" ");
        System.out.println(words.length);
    }
}
