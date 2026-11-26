1. What is time complexity?

Time complexity describes how the number of operations performed by an algorithm grows as the input size increases.


    ![Time Complexity](TimeComplexity.png)

Common Big O Complexities (Best to Worst)


O(1) => Constant Time
======================
        Execution time or memory stays the same regardless of input size

        eg :- Accessing data in a array is constant 
             int[] arr = {1,2,3,4,5,6} 
             arr[3] = 4 

        eg :- Accessing HashMap
            Map<Integer,String> = new HashMap<>();
            mp.put(1,"Apple");
            mp.put(2,"Mango");
            mp.put(3,"Banana");

            mp.get(2); => Mango



         Input size       Operations

            n = 10              1
            n = 100             1
            n = 1000            1
            n = 10000           1
            n = 100000          1    

    Key takeaway: Input size increases, but the number of operations does not grow with it.

        examples:
            - Array element access
            - Stack push/pop
            - Queue operations (usual implementation)
            - HashMap lookup (average case)
            - Swapping two variables

O(log n) => Logarithimic Time
==============================
         Execution time is cut of into half of an input size 

         eg :- Binary Search
            int[] arr = {1,2,3,4,5} Return index of value 5
                low = 0 , high = arr.length-1 ,
                while(low <= high) => loop run until i and j collide
                {
                     mid = low + (high-low)/2 it give the mid value
                     if(arr[mid] == value){
                        return mid
                     }
                     else if(arr[mid] < value ){ // If value is greater it eliminate first half
                        low = mid+1 
                     }
                     else{ // If value is lower it elimate second half
                        hign = mid-1
                     }
                }      

            The number of halvings is logarithmic.

            For example:
            Input size	Maximum halvings
            8	           3
            16	           4
            32	           5
            64	           6
            1,024	       10
            1,048,576	   20

          examples:
            - Binary Search
            - Searching in a balanced Binary Search Tree
            - Finding an element in a sorted structure with logarithmic search
            - Repeatedly dividing a problem into smaller equal parts

O(n) — Linear Time
===================
        It depends on the size of an imput size
        if size grows proportionally increse the  execution time

        eg :- Find elemment in an unsoterd array 
           arr =  {3,2,5,7,1,8} retturn index of 1
           for(int i =0;i<arr.length;i++){
            if(arr[i] == 1) { // It check all element until it found value 1 
                return i;
            }
           }

            This loop almost check every element 
            In Best case scenario value might be 3 it stop at 1st iteration
            In worst case scenario value might be 8 it run through out all the element in array 

            Input size       Operations

            n = 10              10
            n = 100             100
            n = 1000            1000
            n = 10000           10000

        Therefore:
        - Time complexity: O(n)
        - Auxiliary space complexity: O(1)
        examples:
            - Linear Search
            - Finding minimum/maximum
            - Array traversal
            - Calculating sum of array elements
            - Counting occurrences of an element

        Key takeaway: O(n) means the execution time grows linearly as the input size grows.


O(n log n) — Linearithmic Time
===============================

Definition: The algorithm performs approximately n operations across log n levels, or equivalently, its work grows proportionally to n × log n.

This complexity commonly appears in efficient sorting algorithms.

        Examples:
        - Merge Sort
        - Heap Sort
        - Average-case Quick Sort

        Example: Merge Sort

        [8, 4, 2, 6, 1, 3, 7, 5]


        Merge Sort works:
        1. Divide the array into smaller halves until each part contains one element.
        2. Merge those smaller parts back together in sorted order.
        Stage 1: Divide
        [8, 4, 2, 6, 1, 3, 7, 5]

        [8, 4, 2, 6]
        [1, 3, 7, 5]


        [8, 4] [2, 6]

        [1, 3] [7, 5]


        [8] [4] [2] [6] [1] [3] [7] [5]

        The array is divided into 4 levels, including the original array.
        For 8 elements:
        Level 0: 8 elements
        Level 1: 4 + 4 elements
        Level 2: 2 + 2 + 2 + 2 elements
        Level 3: 1 + 1 + 1 + 1 + 1 + 1 + 1 + 1


        The number of division levels is approximately log₂(n).
        Stage 2: Merge
        [8] [4] → [4, 8]
        [2] [6] → [2, 6]
        [1] [3] → [1, 3]
        [7] [5] → [5, 7]

        [4, 8] + [2, 6] → [2, 4, 6, 8]
        [1, 3] + [5, 7] → [1, 3, 5, 7]

        [2, 4, 6, 8] + [1, 3, 5, 7]

        Final:
        [1, 2, 3, 4, 5, 6, 7, 8]


At each level, merging processes approximately n elements.

Number of levels = log n.

Therefore, total work grows as n log n.
Java implementation
public static void mergeSort(int[] arr, int left, int right) {

    if (left >= right) {
        return;
    }

    int mid = left + (right - left) / 2;

    // Divide into two halves
    mergeSort(arr, left, mid);
    mergeSort(arr, mid + 1, right);

    // Merge sorted halves
    merge(arr, left, mid, right);
}


The merge() method combines the two already-sorted sections in linear time relative to their combined size.

For example:
int[] arr = {8, 4, 2, 6, 1, 3, 7, 5};

mergeSort(arr, 0, arr.length - 1);


    - Time complexity: O(n log n)
    - Auxiliary space complexity: O(n) for the usual array-based merge implementation.
     examples:
    - Merge Sort
    - Heap Sort
    - Average-case Quick Sort
    - Efficient divide-and-conquer algorithms

The algorithm divides the array into halves and merges the elements at each level.

- Time: O(n log n)
- Auxiliary space: O(n) for the temporary merge arrays, plus O(log n) recursion stack.


O(n²) — Quadratic Time
=======================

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
Input size       Operations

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

8. Compare all five complexities
This is the most important comparison to remember.
Complexity	Name	Example
O(1)	Constant	Array index access
O(log n)	Logarithmic	Binary Search
O(n)	Linear	Linear Search
O(n log n)	Linearithmic	Merge Sort
O(n²)	Quadratic	Nested loops

How do they grow as input increases?
The following table shows approximate operation counts.
Input size (n)	O(1)	O(log₂ n)	O(n)	O(n log₂ n)	O(n²)
10	1	3	10	33	100
100	1	7	100	664	10,000
1,000	1	10	1,000	9,966	1,000,000
10,000	1	14	10,000	132,877	100,000,000
100,000	1	17	100,000	1,660,964	10,000,000,000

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