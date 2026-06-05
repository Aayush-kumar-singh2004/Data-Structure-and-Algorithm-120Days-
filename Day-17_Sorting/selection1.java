public class selection1 {
    
    // Selection Sort function (Ascending Order)
    public static void selectionSort(int arr[]) {

        int n = arr.length;

        // Outer loop → passes
        for (int i = 0; i < n - 1; i++) {

            // Assume current index has minimum element
            int minPos = i;

            System.out.println("\nPASS " + (i + 1));
            System.out.println("Start index = " + i);

            // Inner loop → find minimum element
            for (int j = i + 1; j < n; j++) {

                System.out.println(
                    "Compare: " + arr[minPos] + " and " + arr[j]
                );

                // ASCENDING ORDER condition
                // Agar chhota element milta hai to minPos update
                if (arr[minPos] > arr[j]) {
                    minPos = j;
                    System.out.println(
                        "New minimum found at index " + minPos
                    );
                }
            }

            // Swap minimum element with element at index i
            int temp = arr[minPos];
            arr[minPos] = arr[i];
            arr[i] = temp;

            // Print array after each pass
            System.out.print("After swap → Array: ");
            printArr(arr);
        }
    }

    // Array print function (SIMPLE FOR LOOP ONLY)
    public static void printArr(int arr[]) {

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    // Main method
    public static void main(String[] args) {

        // Numbers directly written in code
        int arr[] = {5, 4, 1, 3, 2};

        System.out.print("Initial Array: ");
        printArr(arr);

        // Selection sort call
        selectionSort(arr);

        System.out.print("\nFinal Sorted Array (Ascending): ");
        printArr(arr);
    }
}
