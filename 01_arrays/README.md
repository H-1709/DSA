# 01. ARRAYS, STRINGS & MATRIX

##  Big O Notation

- Measures how algorithm efficiency grows with input size (n).
- Describes time and space complexity.

| Complexity | Name | Example |
|---|---|---|
| O(1) | Constant | Array access |
| O(log n) | Logarithmic | Binary Search |
| O(n) | Linear | Linear Search |
| O(n log n) | Linearithmic | Merge Sort |
| O(n²) | Quadratic | Nested loops |

**Important rules:**
- Ignore constants: O(2n) = O(n).
- Ignore smaller terms: O(n² + n) = O(n²).
- Consecutive loops: Add complexity.
- Nested loops: Multiply complexity.

## Arrays

**Definition:**
- Linear data structure storing elements of the same type.
- Fixed size in Java.
- Index starts from 0.
- Elements can be accessed directly using index.

**Declaration:**

```java
int[] arr = {10, 20, 30, 40, 50};
int[] nums = new int[5];
```

**Access and Update:**

```java
System.out.println(arr[0]); // 10
arr[1] = 25;
```

**Traversal:**

```java
for (int i = 0; i < arr.length; i++) {
    System.out.println(arr[i]);
}
```

**Important points:**
- First index = 0.
- Last index = length - 1.
- Array size = arr.length.
- Invalid index causes ArrayIndexOutOfBoundsException.

**Time Complexity:**

| Operation | Complexity |
|---|---|
| Access | O(1) |
| Update | O(1) |
| Search | O(n) |
| Insert at beginning | O(n) |
| Delete with shifting | O(n) |

## Dynamic Array

**Definition:**
- Resizable array.
- Automatically increases capacity when full.
- Uses a normal array internally.

**Important terminology:**
- Size = Number of stored elements.
- Capacity = Total available positions.
- Append = Insert at the end.
- Resize = Increase array capacity.

**Example:**

```text
Capacity = 2, Size = 2

[10] [20]

Append(30) → Resize

Capacity = 4, Size = 3

[10] [20] [30] [ ]
```

**Working:**
1. Create an array with initial capacity.
2. Check if size == capacity.
3. If full, double the capacity.
4. Create a new array.
5. Copy old elements.
6. Insert the new element.
7. Increase size.

**Main Operations:**
- `append(value)` – Add element at the end.
- `get(index)` – Retrieve element.
- `set(index, value)` – Update element.
- `resize()` – Increase capacity.

**Time Complexity:**

| Operation | Complexity |
|---|---|
| Get | O(1) |
| Set | O(1) |
| Resize | O(n) |
| Append | O(1) amortized |
| Append worst case | O(n) |

**Why amortized O(1)?**
- Most append operations take O(1).
- Resizing occasionally takes O(n).
- Doubling capacity makes resizing infrequent.

##  Strings

**Definition:**
- Sequence of characters.
- String is immutable in Java.
- Immutable means its content cannot be changed after creation.

**Declaration:**

```java
String str = "Hello";
```

**Important Methods:**

| Method | Purpose |
|---|---|
| length() | String length |
| charAt(i) | Character at index |
| substring() | Extract part |
| equals() | Compare contents |
| contains() | Check substring |
| indexOf() | Find position |
| toUpperCase() | Uppercase |
| toLowerCase() | Lowercase |

**String vs StringBuilder:**

| String | StringBuilder |
|---|---|
| Immutable | Mutable |
| Creates new object on modification | Modifies existing object |
| Fixed text | Repeated modifications |

**Important:** Use `equals()` to compare String contents, not `==`.

##  2D Arrays / Matrix

**Definition:**
- Array arranged in rows and columns.
- Used to represent matrices and tables.

**Declaration:**

```java
int[][] matrix = {
    {1, 2, 3},
    {4, 5, 6}
};
```

**Access:**

```java
matrix[0][0]; // 1
matrix[1][2]; // 6
```

**Traversal:**

```java
for (int i = 0; i < matrix.length; i++) {
    for (int j = 0; j < matrix[i].length; j++) {
        System.out.print(matrix[i][j] + " ");
    }
    System.out.println();
}
```

**Common Operations:**
- Matrix addition.
- Matrix subtraction.
- Matrix multiplication.
- Transpose.
- Diagonal sum.

**Complexity:**
- Access element: O(1).
- Traverse matrix: O(rows × columns).
- Matrix addition: O(rows × columns).

##  Important Points

- Array size is fixed; Dynamic Array is resizable.
- Array indexing starts at 0.
- Size and capacity are different.
- Dynamic Array doubles capacity when full.
- Append is amortized O(1).
- String is immutable.
- StringBuilder is mutable.
- `arr.length` for arrays.
- `str.length()` for strings.
- 2D arrays use nested loops.

