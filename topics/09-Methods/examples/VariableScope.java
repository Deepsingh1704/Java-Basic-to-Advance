public class VariableScope {
    static int globalValue = 100;

    public static void display() {
        int localValue = 50;
        System.out.println("Local value: " + localValue);
        System.out.println("Global value: " + globalValue);
    }

    public static void main(String[] args) {
        display();
    }
}
