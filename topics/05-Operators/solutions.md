# Solutions: Operators

## 1. Arithmetic operations
```java
public class ArithmeticOperators {
    public static void main(String[] args) {
        int a = 10;
        int b = 3;
        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);
    }
}
```

## 2. Unary operators
```java
public class UnaryOperators {
    public static void main(String[] args) {
        int x = 7;
        System.out.println(-x);
        System.out.println(+x);
    }
}
```

## 3. Relational operators
```java
public class RelationalOperators {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;
        System.out.println(a > b);
        System.out.println(a == b);
        System.out.println(a != b);
    }
}
```

## 4. Logical operators
```java
public class LogicalOperators {
    public static void main(String[] args) {
        boolean a = true;
        boolean b = false;
        System.out.println(a && b);
        System.out.println(a || b);
        System.out.println(!a);
    }
}
```

## 5. Assignment operators
```java
public class AssignmentOperators {
    public static void main(String[] args) {
        int a = 10;
        a += 5;
        a -= 2;
        a *= 2;
        a /= 2;
        a %= 5;
        System.out.println(a);
    }
}
```
