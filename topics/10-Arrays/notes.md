# 10-Arrays

# JAVA MASTER GUIDE – ARRAYS

## 1. Why Arrays?

Suppose you want to store marks of 5 students.

Without arrays:

```java
int a = 90;
int b = 80;
int c = 75;
int d = 65;
int e = 88;
```

If you need 100 students, this becomes painful.

Java solution:

```text
Store similar data under one name.

Array
```

## 2. What is an Array?

An array is a collection of elements of the same data type stored under one variable name.

```java
int[] marks = {90, 80, 70, 60, 50};
```

### Characteristics
- Same data type
- Fixed size
- Contiguous memory conceptually
- Zero-based indexing

## 3. Advantages
- Easy storage
- Easy traversal
- Faster access
- Less code
- Useful in algorithms

## 4. Disadvantages
- Fixed size
- Same data type only
- Insertion in the middle is costly
- Deletion is costly

## 5. Memory Representation

```java
int[] arr = {10, 20, 30, 40};
```

```text
Index:  0   1   2   3
Value: 10  20  30  40
```

Remember: index starts from 0, not 1.

## 6. Declaration

```java
datatype[] arrayName;
```

Example:

```java
int[] arr;
```

This only declares a reference. No memory is allocated yet.

## 7. Creation (Allocation)

```java
arr = new int[5];
```

This allocates memory for 5 integers.

## 8. Initialization

```java
arr[0] = 10;
arr[1] = 20;
arr[2] = 30;
arr[3] = 40;
arr[4] = 50;
```

Shortcut:

```java
int[] arr = {10, 20, 30, 40, 50};
```

## 9. Assignment

```java
arr[2] = 100;
```

The old value 30 is overwritten.

## 10. Default Values

```java
int[] arr = new int[4];
```

Default values:

```text
0 0 0 0
```

Common defaults:
- int -> 0
- double -> 0.0
- float -> 0.0f
- char -> '\u0000'
- boolean -> false
- String -> null

## 11. Index

```java
int[] arr = {10, 20, 30, 40};
```

Indices:

```text
0 1 2 3
```

```java
arr[0] // 10
arr[3] // 40
```

## 12. Accessing Elements

```java
System.out.println(arr[2]);
```

Output:

```text
30
```

## 13. Updating Elements

```java
arr[1] = 50;
```

Now the array becomes:

```text
10 50 30 40
```

## 14. length Property

```java
arr.length
```

If:

```java
int[] arr = {10, 20, 30, 40};
```

Then:

```java
arr.length // 4
```

Important:
- `length` gives the total number of elements
- last index is `length - 1`

## 15. Traversing Arrays

```java
for (int i = 0; i < arr.length; i++) {
    System.out.println(arr[i]);
}
```

Use `< arr.length`, not `<= arr.length`.

## 16. Enhanced for Loop

```java
for (int value : arr) {
    System.out.println(value);
}
```

This is useful for reading values. It gives a copy of each element, so modifying `value` does not change the array.

## 17. Pass by Value

```java
int[] arr = {10, 20, 30};

for (int value : arr) {
    value = value * 2;
}
```

Output remains:

```text
10 20 30
```

Because `value` is a copy, not the actual element.

## 18. ArrayIndexOutOfBoundsException

```java
System.out.println(arr[5]);
```

If the array length is 4, this throws:

```text
ArrayIndexOutOfBoundsException
```

## 19. Examples

### Example 1: Sum of elements

```java
public class ArrayExample {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40};
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        System.out.println("Sum = " + sum);
    }
}
```

### Example 2: Largest element

```java
public class LargestElement {
    public static void main(String[] args) {
        int[] arr = {4, 9, 1, 7};
        int largest = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }

        System.out.println("Largest = " + largest);
    }
}
```

## 20. Dry Run

For:

```java
int[] arr = {10, 20, 30, 40};
```

The loop runs for indices 0, 1, 2, 3.

It prints:

```text
10
20
30
40
```

## 21. Interview Questions

- What is an array?
- Why do we use arrays?
- Why does indexing start from 0?
- What is the difference between declaration and initialization?
- What is `ArrayIndexOutOfBoundsException`?
- What is the difference between `arr.length` and `str.length()`?
- Why does enhanced for loop not modify the array?

## 22. Common Mistakes

- Using `i <= arr.length`
- Accessing `arr[arr.length]`
- Forgetting array index starts from 0
- Confusing arrays with strings

## 23. Cheatsheet

```text
Declaration: datatype[] name;
Creation: name = new datatype[size];
Initialization: name[index] = value;
Shortcut: datatype[] name = {value1, value2};
Access: name[index]
Length: name.length
Traversal: for (int i = 0; i < name.length; i++)
```

## 24. Quiz

1. What is the index of the last element in an array of size 5?
2. What happens if you access `arr[5]` in a 4-element array?
3. What is the default value of `int` in a new array?
4. What is the correct loop condition for traversing an array?

## 25. Practice

- Print all elements of an array
- Find the sum of all elements
- Find the smallest element
- Reverse an array
- Count how many times a value appears

## 26. 2D Arrays

2D arrays are covered in the next section of this guide.

