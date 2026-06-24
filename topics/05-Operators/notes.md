# Operators in Java

An operator is a symbol that performs an operation on one or more values.

Example:

```java
int a = 10;
int b = 20;

int sum = a + b;
```

* `+` is an operator.
* `a` and `b` are operands.

---

# 1. Arithmetic Operators

Arithmetic operators are used for mathematical calculations.

| Operator | Meaning             | Example  |
| -------- | ------------------- | -------- |
| `+`      | Addition            | `10 + 5` |
| `-`      | Subtraction         | `10 - 5` |
| `*`      | Multiplication      | `10 * 5` |
| `/`      | Division            | `10 / 5` |
| `%`      | Modulus / Remainder | `10 % 3` |

Example:

```java
int a = 10;
int b = 3;

System.out.println(a + b); // 13
System.out.println(a - b); // 7
System.out.println(a * b); // 30
System.out.println(a / b); // 3
System.out.println(a % b); // 1
```

## Integer Division

When both operands are integers, Java removes the decimal part.

```java
System.out.println(10 / 3); // 3
System.out.println(5 / 2);  // 2
```

## Floating-Point Division

If at least one operand is `double` or `float`, Java keeps the decimal result.

```java
System.out.println(10.0 / 3); // 3.3333333333333335
System.out.println(10 / 3.0); // 3.3333333333333335
System.out.println(5.0 / 2);  // 2.5
```

Rule:

```text
int / int = int
double / int = double
int / double = double
```

## Modulus Operator

`%` returns the remainder after division.

```java
System.out.println(10 % 3); // 1
```

For `10 / 3`:

* Dividend = `10`
* Divisor = `3`
* Quotient = `3`
* Remainder = `1`

---

# 2. Relational Operators

Relational operators compare two values.

They always return `true` or `false`.

| Operator | Meaning                  |
| -------- | ------------------------ |
| `==`     | Equal to                 |
| `!=`     | Not equal to             |
| `>`      | Greater than             |
| `<`      | Less than                |
| `>=`     | Greater than or equal to |
| `<=`     | Less than or equal to    |

Example:

```java
int a = 10;
int b = 5;

System.out.println(a == b); // false
System.out.println(a != b); // true
System.out.println(a > b);  // true
System.out.println(a < b);  // false
System.out.println(a >= b); // true
System.out.println(a <= b); // false
```

Important:

```text
=  means assignment
== means comparison
```

---

# 3. Logical Operators

Logical operators combine or reverse boolean conditions.

| Operator | Meaning     |   |            |
| -------- | ----------- | - | ---------- |
| `&&`     | Logical AND |   |            |
| `        |             | ` | Logical OR |
| `!`      | Logical NOT |   |            |

## AND Operator: `&&`

The result is `true` only when both conditions are true.

| Condition 1 | Condition 2 | Result |
| ----------- | ----------- | ------ |
| true        | true        | true   |
| true        | false       | false  |
| false       | true        | false  |
| false       | false       | false  |

Example:

```java
int age = 20;
boolean hasId = true;

System.out.println(age >= 18 && hasId); // true
```

## OR Operator: `||`

The result is `true` when at least one condition is true.

| Condition 1 | Condition 2 | Result |
| ----------- | ----------- | ------ |
| true        | true        | true   |
| true        | false       | true   |
| false       | true        | true   |
| false       | false       | false  |

Example:

```java
boolean hasCash = false;
boolean hasCard = true;

System.out.println(hasCash || hasCard); // true
```

## NOT Operator: `!`

`!` reverses a boolean value.

```java
boolean isLoggedIn = true;

System.out.println(!isLoggedIn); // false
```

## Short-Circuiting

Java uses short-circuit evaluation with `&&` and `||`.

* In `false && anything`, Java does not check the second condition.
* In `true || anything`, Java does not check the second condition.

Example:

```java
int age = 15;

System.out.println(age >= 18 && ++age > 16);
```

The second condition does not run because `age >= 18` is false.

---

# 4. Assignment Operators

Assignment operators store or update values in variables.

| Operator | Meaning             | Example  |
| -------- | ------------------- | -------- |
| `=`      | Assign              | `a = 10` |
| `+=`     | Add and assign      | `a += 5` |
| `-=`     | Subtract and assign | `a -= 5` |
| `*=`     | Multiply and assign | `a *= 5` |
| `/=`     | Divide and assign   | `a /= 5` |
| `%=`     | Modulus and assign  | `a %= 5` |

Example:

```java
int a = 10;

a += 5; // 15
a -= 2; // 13
a *= 2; // 26
a /= 2; // 13
a %= 5; // 3
```

`a += 5` is similar to:

```java
a = a + 5;
```

For `byte`, `short`, and `char`, `+=` performs an automatic cast:

```java
byte a = 10;
a += 1; // works
```

---

# 5. Increment and Decrement Operators

| Operator | Meaning             |
| -------- | ------------------- |
| `++`     | Increase value by 1 |
| `--`     | Decrease value by 1 |

```java
int a = 10;

a++;
System.out.println(a); // 11

a--;
System.out.println(a); // 10
```

## Pre-Increment: `++a`

First increment, then use the value.

```java
int a = 5;
System.out.println(++a); // 6
```

## Post-Increment: `a++`

First use the value, then increment.

```java
int a = 5;

System.out.println(a++); // 5
System.out.println(a);   // 6
```

## Pre-Decrement: `--a`

First decrease, then use the value.

```java
int a = 5;
System.out.println(--a); // 4
```

## Post-Decrement: `a--`

First use the value, then decrease.

```java
int a = 5;

System.out.println(a--); // 5
System.out.println(a);   // 4
```

Avoid confusing expressions such as:

```java
int result = a++ + ++a;
```

---

# 6. Ternary Operator

The ternary operator is a short form of `if-else`.

Syntax:

```java
condition ? valueIfTrue : valueIfFalse;
```

Example:

```java
int age = 18;

String result = age >= 18 ? "Adult" : "Minor";

System.out.println(result); // Adult
```

Example: find the maximum value.

```java
int a = 10;
int b = 20;

int max = a > b ? a : b;

System.out.println(max); // 20
```

Use ternary operators for short and simple conditions.

---

# 7. Operator Precedence

Operator precedence decides which operation Java performs first.

Important order:

```text
()
↓
++ and --
↓
* / %
↓
+ -
↓
< > <= >=
↓
== !=
↓
&&
↓
||
↓
? :
↓
= += -= *= /= %=
```

Example:

```java
System.out.println(10 + 20 * 3); // 70
```

Because multiplication runs first:

```text
20 * 3 = 60
10 + 60 = 70
```

## Parentheses

Parentheses have the highest priority.

```java
System.out.println((10 + 20) * 3); // 90
```

---

# 8. Operator Associativity

When operators have the same precedence, Java usually evaluates from left to right.

```java
System.out.println(20 % 3 * 2);
```

Working:

```text
20 % 3 = 2
2 * 2 = 4
```

Output: `4`

```java
System.out.println(20 / 5 * 2);
```

Working:

```text
20 / 5 = 4
4 * 2 = 8
```

Output: `8`

---

# Common Mistakes

❌ `10 / 3` gives `3.333`

✅ `10 / 3` gives `3` because both operands are integers.

---

❌ `%` gives quotient.

✅ `%` gives remainder.

---

❌ `=` compares values.

✅ `=` assigns a value. Use `==` for comparison.

---

❌ `a++` and `++a` always behave the same.

✅ Both increase by 1, but their value is used at different times.

---

❌ Use a ternary operator for large conditions.

✅ Use `if-else` when the condition is long or complex.
