1. What is time complexity?

Time complexity describes how the number of operations performed by an algorithm grows as the input size increases.


    ![Time Complexity](TimeComplexity.png)



Compare all five complexities
    This is the most important comparison to remember.
    Complexity	Name	Example
    O(1)	Constant	Array index access
    O(log n)	Logarithmic	Binary Search
    O(n)	Linear	Linear Search
    O(n log n)	Linearithmic	Merge Sort
    O(n²)	Quadratic	Nested loops

How do they grow as input increases?
The following table shows approximate operation counts.
Input size(n)	      O(1)	       O(log₂ n)	    O(n)	     O(n log₂ n)	     O(n²)
10	                   1	          3	             10	             33	              100
100	                   1	          7	             100	         664	          10,000
1,000	               1	          10	         1,000	         9,966	          1,000,000
10,000	               1	          14	         10,000	         132,877	      100,000,000
100,000	               1	          17	         100,000	     1,660,964	      10,000,000,000

Notice how quickly O(n²) grows compared with O(n log n).

For large input sizes, choosing the right algorithm can make an enormous difference.


9. How to identify time complexity from code
This is especially important in technical interviews.

Let's understand some common patterns.
Pattern 1: A single statement
int a = 10;
int b = 20;
int c = a + b;


There are a fixed number of operations.

Time complexity: O(1)
Pattern 2: A single loop
for (int i = 0; i < n; i++) {
    System.out.println(i);
}


The loop executes n times.

Time complexity: O(n)
Pattern 3: Two independent loops
for (int i = 0; i < n; i++) {
    System.out.println(i);
}

for (int j = 0; j < n; j++) {
    System.out.println(j);
}


First loop: n operations.

Second loop: n operations.

Total:
\[
n+n=2n
\]

We remove the constant factor.

Time complexity: O(n)

Important: Two sequential loops are not automatically O(n²).
Pattern 4: Nested loops
for (int i = 0; i < n; i++) {

    for (int j = 0; j < n; j++) {

        System.out.println(i + " " + j);
    }
}


Outer loop: n.

Inner loop: n for every outer iteration.

Total:
\[
n \times n=n^2
\]

Time complexity: O(n²)
Pattern 5: A loop that doubles its variable
for (int i = 1; i < n; i = i * 2) {

    System.out.println(i);
}


Let's dry run for n = 32.
i = 1
i = 2
i = 4
i = 8
i = 16

Stop when i = 32


The variable doubles in every iteration.

Number of iterations:
\[
\log_2(n)
\]

Time complexity: O(log n)
Pattern 6: Nested loops with different growth
for (int i = 0; i < n; i++) {

    for (int j = 0; j < 10; j++) {

        System.out.println(i + " " + j);
    }
}


Outer loop: n.

Inner loop: 10 (constant).

Total:
\[
10n=O(n)
\]

Time complexity: O(n), not O(n²).

This is a common interview trap!
Pattern 7: A triangular nested loop
for (int i = 0; i < n; i++) {

    for (int j = i; j < n; j++) {

        System.out.println(i + " " + j);
    }
}


Let's count the iterations:
i = 0 → n operations
i = 1 → n - 1 operations
i = 2 → n - 2 operations
...
i = n-1 → 1 operation


Total:
\[
n+(n-1)+(n-2)+\cdots+1
\]

\[
=\frac{n(n+1)}{2}
\]

After removing lower-order terms and constants:

Time complexity: O(n²).

10. Three important rules for Big-O analysis
Remember these rules when analyzing any algorithm.

Rule 1: Remove constant factors
for (int i = 0; i < 5 * n; i++) {
    System.out.println(i);
}


Complexity is O(5n), simplified to O(n).

Rule 2: Keep the highest-growing term

Suppose an algorithm performs:
\[
n^2+5n+10
\]

The highest-growing term dominates as n becomes large.

Therefore:
\[
O(n^2)
\]

Rule 3: Sequential operations are added; nested operations are multiplied.
// First operation
for (int i = 0; i < n; i++) { }

// Second operation
for (int j = 0; j < n; j++) { }


Total: O(n + n) = O(n).

But:
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) { }
}


Total: O(n × n) = O(n²).

11. Time complexity vs space complexity
These are two different measurements.
Time complexity	Space complexity
Measures operation growth	Measures memory usage growth
How much work does the algorithm do?	How much extra memory does it need?
Example: Binary Search O(log n)	Iterative Binary Search O(1)

Example:
public static int findMax(int[] arr) {

    int max = arr[0];

    for (int i = 1; i < arr.length; i++) {

        if (arr[i] > max) {
            max = arr[i];
        }
    }

    return max;
}


Time complexity: O(n).

Auxiliary space complexity: O(1).

Why?
- We examine every element.
- We only use one extra variable, max.
- We do not create another array proportional to the input size.
For interviews, learn to calculate both time and auxiliary space complexity.

12. Important interview concept: Best, Average and Worst cases
Consider Linear Search:
int[] arr = {10, 20, 30, 40, 50};
int target = 10;


The target is at the first index.

Only one comparison is required.
Best case: O(1)
Now consider:
int[] arr = {10, 20, 30, 40, 50};
int target = 30;


We need three comparisons.

This is an example of an average-position search.

For an unsorted array with equally likely target positions, the average number of comparisons is approximately (n + 1) / 2, giving O(n).

Finally:
int[] arr = {10, 20, 30, 40, 50};
int target = 100;


We examine every element and fail to find the target.
Worst case: O(n)
Case	Linear Search
Best	O(1)
Average	O(n)
Worst	O(n)

Interview tip: Unless specified otherwise, Big-O analysis often refers to the worst-case time complexity. Always check the problem and state your assumption.