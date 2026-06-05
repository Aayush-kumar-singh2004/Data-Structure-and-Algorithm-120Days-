public class BubbleDryRun {

    public static void bubbleSort(int arr[]) {

        int n = arr.length;

        // Outer loop → passes
        for (int i = 0; i < n - 1; i++) {
            System.out.println("\nPASS " + (i + 1));

            // Inner loop → comparisons
            for (int j = 0; j < n - 1 - i; j++) {

                // Printing comparison
                System.out.println(
                    "Compare: " + arr[j] + " and " + arr[j + 1]
                );

                // If left element is bigger, swap
                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    System.out.print("Swap → Array: ");
                    printArr(arr);
                } else {
                    System.out.print("No Swap → Array: ");
                    printArr(arr);
                }
            }
        }
    }

    // Array print function
    public static void printArr(int arr[]) {
        for (int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        // Numbers directly written in code
        int arr[] = {5, 4, 1, 3, 2};

        System.out.print("Initial Array: ");
        printArr(arr);

        bubbleSort(arr);

        System.out.print("\nFinal Sorted Array: ");
        printArr(arr);
    }
}

/*
Bubble Sort Dry Run (Step by Step)

Initial Array
[5, 4, 1, 3, 2]

Pass 1 (i = 0)

Compare adjacent elements:

5 > 4 → swap → [4, 5, 1, 3, 2]

5 > 1 → swap → [4, 1, 5, 3, 2]

5 > 3 → swap → [4, 1, 3, 5, 2]

5 > 2 → swap → [4, 1, 3, 2, 5]

Largest element 5 last me chala gaya ✔️

Pass 2 (i = 1)

4 > 1 → swap → [1, 4, 3, 2, 5]

4 > 3 → swap → [1, 3, 4, 2, 5]

4 > 2 → swap → [1, 3, 2, 4, 5]

Second largest 4 apni jagah pe ✔️

Pass 3 (i = 2)

1 > 3 → no swap → [1, 3, 2, 4, 5]

3 > 2 → swap → [1, 2, 3, 4, 5]

Pass 4 (i = 3)

1 > 2 → no swap

Array fully sorted ✔️

Final Output

1 2 3 4 5

Important Interview Points

Time Complexity
Best Case: O(n) (already sorted, with optimization)
Average Case: O(n²)
Worst Case: O(n²)

Space Complexity
O(1) (In-place sorting)

Sorting Type
In-place
Stable sorting algorithm
*/

/*
    Initial Array
[5, 4, 1, 3, 2]

Pass 1 (i = 0)
Step	j	Compare	Swap?	Array State
1	0	5 & 4	Yes	4 5 1 3 2
2	1	5 & 1	Yes	4 1 5 3 2
3	2	5 & 3	Yes	4 1 3 5 2
4	3	5 & 2	Yes	4 1 3 2 5

Largest element 5 last position pe fix ho gaya ✔️

Pass 2 (i = 1)
Step	j	Compare	Swap?	Array State
1	0	4 & 1	Yes	1 4 3 2 5
2	1	4 & 3	Yes	1 3 4 2 5
3	2	4 & 2	Yes	1 3 2 4 5

Second largest 4 apni jagah pe ✔️

Pass 3 (i = 2)
Step	j	Compare	Swap?	Array State
1	0	1 & 3	No	1 3 2 4 5
2	1	3 & 2	Yes	1 2 3 4 5
Pass 4 (i = 3)
Step	j	Compare	Swap?	Array State
1	0	1 & 2	No	1 2 3 4 5

No swaps → Array already sorted ✔️

Final Sorted Array

1 2 3 4 5
*/