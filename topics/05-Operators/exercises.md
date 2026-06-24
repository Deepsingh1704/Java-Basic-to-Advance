# Operators Exercises

## Arithmetic Operators

### Q1

What is an operator?

**Answer:**
An operator is a symbol that performs an operation on one or more operands.

---

### Q2

Write the five arithmetic operators.

**Answer:**
`+`, `-`, `*`, `/`, `%`

---

### Q3

Predict the output:

```java
System.out.println(10 / 3);
```

**Answer:**
`3`
Because both operands are `int`, Java removes the decimal part.

---

### Q4

Predict the output:

```java
System.out.println(10.0 / 3);
```

**Answer:**
`3.3333333333333335`
Because one operand is `double`.

---

### Q5

Predict the output:

```java
System.out.println(10 % 3);
```

**Answer:**
`1`
Because `%` returns the remainder.

---

### Q6

Predict the output:

```java
System.out.println(20 % 3 * 2);
```

**Answer:**
`4`

Working:

```text
20 % 3 = 2
2 * 2 = 4
```

---

### Q7

Predict the output:

```java
System.out.println(10 + 20 * 3);
```

**Answer:**
`70`
Because multiplication runs before addition.

---

### Q8

Predict the output:

```java
System.out.println((10 + 20) * 3);
```

**Answer:**
`90`
Because parentheses run first.

---

## Relational Operators

### Q9

What do relational operators return?

**Answer:**
`true` or `false`

---

### Q10

What is the difference between `=` and `==`?

**Answer:**
`=` assigns a value.
`==` compares two values.

---

### Q11

Predict the output:

```java
System.out.println(10 > 5);
System.out.println(10 == 5);
System.out.println(10 != 5);
```

**Answer:**

```text
true
false
true
```

---

## Logical Operators

### Q12

What is the result of:

```java
true && false
```

**Answer:**
`false`

---

### Q13

What is the result of:

```java
true || false
```

**Answer:**
`true`

---

### Q14

What is the result of:

```java
!true
```

**Answer:**
`false`

---

### Q15

What is short-circuiting?

**Answer:**
With `&&`, Java does not check the second condition if the first condition is `false`.

With `||`, Java does not check the second condition if the first condition is `true`.

---

### Q16

Predict the output:

```java
int age = 15;

System.out.println(age >= 18 && ++age > 16);
System.out.println(age);
```

**Answer:**

```text
false
15
```

The second condition does not run because the first condition is false.

---

## Assignment Operators

### Q17

What is the final value of `a`?

```java
int a = 10;

a += 5;
a -= 2;
a *= 2;
a /= 2;
a %= 5;
```

**Answer:**
`3`

---

### Q18

What is `a += 5` similar to?

**Answer:**

```java
a = a + 5;
```

---

## Increment and Decrement

### Q19

Predict the output:

```java
int a = 5;

System.out.println(a++);
System.out.println(a);
```

**Answer:**

```text
5
6
```

---

### Q20

Predict the output:

```java
int a = 5;

System.out.println(++a);
```

**Answer:**
`6`

---

### Q21

What is the difference between `a++` and `++a`?

**Answer:**
`a++` uses the current value first, then increments it.
`++a` increments the value first, then uses it.

---

## Ternary Operator

### Q22

Write the syntax of the ternary operator.

**Answer:**

```java
condition ? valueIfTrue : valueIfFalse;
```

---

### Q23

Predict the output:

```java
int age = 17;

String result = age >= 18 ? "Adult" : "Minor";

System.out.println(result);
```

**Answer:**
`Minor`

---

### Q24

Predict the output:

```java
int a = 10;
int b = 20;

int max = a > b ? a : b;

System.out.println(max);
```

**Answer:**
`20`

---

## Practice Tasks

### Task 1

Create a program that prints whether a number is even or odd using `%`.

Hint:

```java
number % 2 == 0
```

---

### Task 2

Create a program that finds the larger number between two integers using the ternary operator.

---

### Task 3

Create a program that checks whether a person can vote.

Conditions:

```text
Age must be 18 or more.
```

Use a relational operator and ternary operator.

---

### Task 4

Create a program that checks whether a student passes.

Conditions:

```text
Marks must be 40 or more.
Attendance must be 75 or more.
```

Use `&&`.
