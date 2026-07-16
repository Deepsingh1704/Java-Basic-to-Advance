public class StringMethods {
    public static void main(String[] args) {
        String text = "Hello Java";

        System.out.println(text.length());
        System.out.println(text.charAt(0));
        System.out.println(text.toUpperCase());
        System.out.println(text.toLowerCase());
        System.out.println(text.substring(0, 5));
        System.out.println(text.contains("Java"));
        System.out.println(text.replace('l', 'L'));
        System.out.println(text.trim());
        System.out.println(text.startsWith("He"));
        System.out.println(text.endsWith("va"));
        System.out.println(text.indexOf('a'));
        System.out.println(text.lastIndexOf('a'));
        System.out.println(text.concat("!"));
    }
}
