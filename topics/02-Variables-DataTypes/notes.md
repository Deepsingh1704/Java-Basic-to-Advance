# 02-Variables-DataTypes
# Variables and Data Types

## Memory

Programs store data inside memory (RAM).

Memory can be thought of as many storage boxes where values are stored.

---

## Variable

A variable is a named memory location used to store data.

Example:

int age = 21;

Here:

int  -> Data Type
age  -> Variable Name
21   -> Value (Literal)

---

## Declaration

Creating a variable.

Example:

int age;

---

## Initialization

Assigning a value to a variable.

Example:

age = 21;

---

## Declaration + Initialization

Example:

int age = 21;

---

# Primitive Data Types

| Data Type | Size |
|------------|--------|
| byte | 1 byte |
| short | 2 bytes |
| int | 4 bytes |
| long | 8 bytes |
| float | 4 bytes |
| double | 8 bytes |
| char | 2 bytes |
| boolean | true / false |

---

# Default Literal Types

10      -> int

10L     -> long

10.5    -> double

10.5f   -> float

'A'     -> char

true    -> boolean

---

# Data Type Ranges

byte

-128 to 127

short

-32768 to 32767

int

-2147483648 to 2147483647

long

-2^63 to 2^63 - 1

---

# Range Formula

Minimum = -2^(n-1)

Maximum = 2^(n-1) - 1

n = Number of Bits

---

# Overflow

Overflow happens when a value exceeds the maximum range of a data type.

Example:

byte x = 127;
x++;

Output:

-128

Reason:

127 + 1 exceeds byte range and wraps around to -128.

---

# Type Promotion

When arithmetic operations are performed on:

- byte
- short
- char

Java automatically promotes them to int.

Example:

byte a = 10;
byte b = 20;

byte c = a + b;

Compilation Error

Reason:

a + b becomes int.

Java sees:

byte = int

which requires narrowing conversion.

---

# Common Mistakes

❌ byte c = a + b;

✅ int c = a + b;

---

❌ Thinking 127 + 1 becomes 128 in byte.

✅ It becomes -128 because of overflow.

---

❌ Thinking a++ behaves like a = a + 1

✅ ++ has special compiler handling.