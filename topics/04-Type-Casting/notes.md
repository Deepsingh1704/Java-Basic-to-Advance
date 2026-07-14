# 04-Type-Casting

## Type Casting in Java
Type casting is the process of converting a value from one type to another.

### 1. Widening Casting
This happens automatically when converting a smaller type to a larger type.

Example:
```java
int x = 10;
long y = x;
```

### 2. Narrowing Casting
This requires explicit casting because data may be lost.

Example:
```java
double d = 9.78;
int i = (int) d;
```

### 3. Character Conversion
A `char` can be converted into an `int` and vice versa.

### 4. Arithmetic Promotion
When mixing `byte`, `short`, or `char` in arithmetic operations, Java promotes them to `int` first.

