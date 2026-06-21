# Exercises

## Q1

What is a variable?

Answer:

A variable is a named memory location used to store data.

---

## Q2

Difference between declaration and initialization?

Answer:

Declaration creates the variable.

Initialization assigns a value to the variable.

---

## Q3

For:

int age = 21;

Identify:

int
age
21

Answer:

int -> Data Type

age -> Variable Name

21 -> Literal / Value

---

## Q4

What is the size of:

int
long
double
char

Answer:

int -> 4 bytes

long -> 8 bytes

double -> 8 bytes

char -> 2 bytes

---

## Q5

Why can't 8000000000 be stored in int?

Answer:

Because it exceeds the range of int.

---

## Q6

Why does:

byte x = 127;
x++;

print -128?

Answer:

Because 127 is the maximum value of byte.
Adding 1 causes overflow and wraps around to -128.

---

## Q7

Why does this fail?

byte a = 10;
byte b = 20;

byte c = a + b;

Answer:

Java promotes byte values to int during arithmetic operations.
The result becomes int.
Assigning int to byte requires narrowing conversion.