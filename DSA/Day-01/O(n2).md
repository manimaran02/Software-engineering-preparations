# O(n²) — Quadratic Time


Can become expensive for large inputs
Definition: The number of operations grows approximately as the square of the input size.

This commonly happens when you have a nested loop, where both loops iterate over the input.
Example 1: Nested loops
public static void printPairs(int[] arr) {

    for (int i = 0; i < arr.length; i++) {

        for (int j = 0; j < arr.length; j++) {

            System.out.println(arr[i] + ", " + arr[j]);
        }
    }
}


Suppose:
arr = [10, 20, 30]


The outer loop executes 3 times.

For every outer-loop iteration, the inner loop also executes 3 times.

Let's count:
Outer loop	Inner loop operations
i = 0	3
i = 1	3
i = 2	3
Total	9

Therefore:
\[
n \times n = n^2
\]

For n = 3:
\[
3^2 = 9
\]

For n = 100:
\[
100^2 = 10,000
\]

For n = 1,000:
\[
1000^2 = 1,000,000
\]

Example 2: Bubble Sort
Bubble Sort repeatedly compares adjacent elements and swaps them if they are in the wrong order.
public static void bubbleSort(int[] arr) {

    int n = arr.length;

    for (int i = 0; i < n - 1; i++) {

        for (int j = 0; j < n - i - 1; j++) {

            if (arr[j] > arr[j + 1]) {

                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
    }
}


For example:
Input:
[5, 3, 4, 1, 2]

Pass 1:
[3, 4, 1, 2, 5]

Pass 2:
[3, 1, 2, 4, 5]

Pass 3:
[1, 2, 3, 4, 5]


In the usual implementation:
- Worst-case time: O(n²)
- Average-case time: O(n²)
- Best-case time: O(n²) for this unoptimized version.
- Auxiliary space: O(1).
An optimized Bubble Sort with a swap flag can achieve O(n) best-case time when the input is already sorted.
Visual understanding


##            Input size       Operations

                n = 10              100
                n = 100             10,000
                n = 1000            1,000,000
                n = 10000           100,000,000


Interview examples:
- Basic nested-loop pair comparisons
- Bubble Sort
- Selection Sort
- Insertion Sort (average and worst case)
- Comparing every element with every other element