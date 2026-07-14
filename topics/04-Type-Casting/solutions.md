# Solutions: Type Casting

## 1. Widening example
```java
public class Widening {
    public static void main(String[] args) {
        int number = 100;
        long bigNumber = number;
        System.out.println(bigNumber);
    }
}
```

## 2. Narrowing example
```java
public class Narrowing {
    public static void main(String[] args) {
        double value = 9.78;
        int result = (int) value;
        System.out.println(result);
    }
}
```

## 3. ASCII value of a character
```java
public class CharConversion {
    public static void main(String[] args) {
        char ch = 'A';
        int ascii = ch;
        System.out.println(ascii);
    }
}
```

## 4. Byte promotion
```java
public class BytePromotion {
    public static void main(String[] args) {
        byte a = 10;
        byte b = 20;
        int sum = a + b;
        System.out.println(sum);
    }
}
```

## 5. Data loss during narrowing
```java
public class NarrowingLoss {
    public static void main(String[] args) {
        double price = 45.99;
        int rounded = (int) price;
        System.out.println(rounded);
    }
}
```
