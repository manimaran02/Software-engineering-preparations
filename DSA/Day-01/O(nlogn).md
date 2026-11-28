# O(n log n) — Linearithmic Time


Definition: The algorithm performs approximately n operations across log n levels, or equivalently, its work grows proportionally to n × log n.

This complexity commonly appears in efficient sorting algorithms.

##        Examples:
        - Merge Sort
        - Heap Sort
        - Average-case Quick Sort

        Example: Merge Sort

        [8, 4, 2, 6, 1, 3, 7, 5]


##        Merge Sort works:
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
