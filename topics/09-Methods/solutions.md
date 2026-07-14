# Solutions: Methods

## 1. Greeting method
```java
public class BasicMethods {
    public static void greet() {
        System.out.println("Hello from a method");
    }

    public static void main(String[] args) {
        greet();
    }
}
```

## 2. Sum method
```java
public class ReturnType {
    public static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        int result = add(3, 4);
        System.out.println(result);
    }
}
```

## 3. Parameterized method
```java
public class ParametersArguments {
    public static void greet(String name) {
        System.out.println("Hello, " + name);
    }

    public static void main(String[] args) {
        greet("Asha");
    }
}
```

## 4. Overloading example
```java
public class MethodOverloading {
    public static int add(int a, int b) {
        return a + b;
    }

    public static double add(double a, double b) {
        return a + b;
    }
}
```
