
public class bubbledesending {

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
                
                   // DESCENDING ORDER CONDITION
                // Agar left chhota hai, to swap
                // If left element is smaller, swap
                if (arr[j] < arr[j + 1]) {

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
        for (int i = 0; i < arr.length; i++) {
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
