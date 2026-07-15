# 2D Arrays

# JAVA MASTER GUIDE – 2D ARRAYS

## 19. Why 2D Arrays?

Suppose a teacher wants to store marks for students across subjects.

```text
Student   Math   Science   English
Rahul      90      80        70
Aman       75      85        95
Neha       88      91        79
```

This data is naturally represented as rows and columns.

A 2D array helps store such tabular data.

## 20. Definition

A 2D array is an array whose elements are themselves arrays.

```java
int[][] matrix = {
    {10, 20, 30},
    {40, 50, 60},
    {70, 80, 90}
};
```

## 21. Declaration

```java
datatype[][] arrayName;
```

Example:

```java
int[][] matrix;
```

## 22. Creation

```java
matrix = new int[3][4];
```

This creates:
- 3 rows
- 4 columns
- 12 elements total

## 23. Initialization

```java
matrix[0][0] = 10;
matrix[0][1] = 20;
matrix[1][2] = 50;
```

Or using shorthand:

```java
int[][] matrix = {
    {10, 20, 30},
    {40, 50, 60},
    {70, 80, 90}
};
```

## 24. Memory Representation

```text
matrix
┌─────────────┐
│ Row 0 │ -> 10 20
│ Row 1 │ -> 30 40
│ Row 2 │ -> 50 60
└─────────────┘
```

Each row is itself a 1D array.

## 25. Accessing Elements

```java
matrix[row][column]
```

Example:

```java
System.out.println(matrix[1][0]);
```

Output:

```text
30
```

## 26. matrix.length

```java
matrix.length
```

Returns the number of rows.

## 27. matrix[row].length

```java
matrix[0].length
```

Returns the number of columns in that row.

## 28. Traversing Matrix

```java
for (int row = 0; row < matrix.length; row++) {
    for (int col = 0; col < matrix[row].length; col++) {
        System.out.print(matrix[row][col] + " ");
    }
    System.out.println();
}
```

## 29. Scanner Input

```java
Scanner sc = new Scanner(System.in);
int[][] matrix = new int[3][3];

for (int row = 0; row < matrix.length; row++) {
    for (int col = 0; col < matrix[row].length; col++) {
        matrix[row][col] = sc.nextInt();
    }
}
```

## 30. Enhanced For Loop

```java
for (int[] row : matrix) {
    for (int value : row) {
        System.out.print(value + " ");
    }
    System.out.println();
}
```

Important: the outer loop variable is an array, not a single integer.

## 31. Jagged Array

A jagged array is a 2D array where rows can have different lengths.

```java
int[][] jagged = new int[3][];
jagged[0] = new int[2];
jagged[1] = new int[4];
jagged[2] = new int[1];
```

This is useful when rows do not need equal sizes.

## 32. Common Mistakes

- Using `matrix.length` in the inner loop
- Starting index from 1 instead of 0
- Using `i <= arr.length` instead of `< arr.length`
- Thinking the enhanced for loop changes the actual array

## 33. Time Complexity

- Access: O(1)
- Update: O(1)
- Traversal of a 2D array: O(rows × columns)

## 34. Interview Questions

- What is a 2D array?
- What is the difference between `matrix.length` and `matrix[row].length`?
- What is a jagged array?
- Why do we use nested loops for 2D arrays?
- What is stored inside a 2D array?

## 35. Important Notes

- A 2D array is not a matrix in the mathematical sense only; in Java it is an array of arrays.
- Every row can have its own length in a jagged array.
- Use nested loops to traverse all elements.

## 36. Cheatsheet

```text
Declaration: datatype[][] name;
Creation: name = new datatype[rows][cols];
Access: name[row][col]
Rows: name.length
Columns: name[row].length
Traversal: nested loops
```

## 37. Quiz

1. What is the index of the first element in a 2D array?
2. How many rows are there in `new int[3][4]`?
3. What is the output of `matrix[0][0]` for `{ {10,20}, {30,40} }`?
4. What is the difference between `matrix.length` and `matrix[0].length`?

## 38. Practice

- Print a 2D array in row-wise format
- Find the sum of all elements in a 2D array
- Find the largest element in a 2D array
- Create a jagged array and traverse it
- Take input for a 3x3 matrix using `Scanner`
