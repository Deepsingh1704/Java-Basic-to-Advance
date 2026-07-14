# Solutions: Loops

## 1. Print numbers from 1 to 10
```java
public class ForLoop {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
    }
}
```

## 2. Print even numbers
```java
public class WhileLoop {
    public static void main(String[] args) {
        int i = 2;
        while (i <= 20) {
            System.out.println(i);
            i += 2;
        }
    }
}
```

## 3. Multiplication table
```java
public class NestedLoops {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print(i * j + " ");
            }
            System.out.println();
        }
    }
}
```
