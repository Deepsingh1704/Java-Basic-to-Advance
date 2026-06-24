# Exercises

## Q1

What is a literal?

Answer:

A fixed value written directly in source code.

---

## Q2

What is the default type of:

10

Answer:

int

---

## Q3

What is the default type of:

10.5

Answer:

double

---

## Q4

What is the default type of:

'A'

Answer:

char

---

## Q5

Difference between widening and narrowing casting?

Answer:

Widening:
Smaller type → Larger type

Narrowing:
Larger type → Smaller type

---

## Q6

Why does this fail?

byte a = 10;
byte b = 20;
byte c = a + b;

Answer:

Java promotes byte values to int during arithmetic operations.

---

## Q7

What is type promotion?

Answer:

Automatic conversion of byte, short and char to int during arithmetic operations.

Guess the outputs: 

# Difference Between Arithmetic and String Concatenation

## Arithmetic Operation

When Java performs arithmetic operations on numbers or characters, it calculates a numeric result.

Example:

```java
System.out.println('A' + 'B');
```

Internal Working:

```text
'A' = 65
'B' = 66

65 + 66 = 131
```

Output:

```text
131
```

Reason:

During arithmetic operations, `char`, `byte`, and `short` are promoted to `int`.

---

## String Concatenation

When at least one operand is a String, Java joins values together instead of performing arithmetic.

Example:

```java
System.out.println("" + 'A' + 'B');
```

Internal Working:

```text
"" + 'A'
= "A"

"A" + 'B'
= "AB"
```

Output:

```text
AB
```

Reason:

Once a String is involved, Java performs string concatenation.

---

## Left-to-Right Evaluation

Java evaluates expressions from left to right.

Example:

```java
System.out.println('A' + 'B' + "");
```

Internal Working:

```text
'A' + 'B'
= 65 + 66
= 131

131 + ""
= "131"
```

Output:

```text
131
```

---

## Compare

### Example 1

```java
System.out.println('A' + 'B');
```

Output:

```text
131
```

Reason:

Arithmetic operation.

---

### Example 2

```java
System.out.println("" + 'A' + 'B');
```

Output:

```text
AB
```

Reason:

String concatenation starts from the first operation.

---

### Example 3

```java
System.out.println('A' + 'B' + "");
```

Output:

```text
131
```

Reason:

Arithmetic happens first, then String concatenation.

---

## Important Rule

If no String is involved:

```java
'A' + 'B'
```

➡ Arithmetic Operation

If a String is involved:

```java
"" + 'A' + 'B'
```

➡ String Concatenation

---

## Interview Trick Questions

```java
System.out.println('A' + 1);
```

Output:

```text
66
```

---

```java
System.out.println("" + ('A' + 1));
```

Output:

```text
66
```

---

```java
System.out.println((char)('A' + 1));
```

Output:

```text
B
```

Reason:

65 + 1 = 66

(char)66 = 'B'

```
```
