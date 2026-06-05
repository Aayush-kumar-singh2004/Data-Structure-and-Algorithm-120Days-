public class Quick2 {
     
    public static void quickSort(int arr[], int low, int high) {
        if (low < high) {

            // find pivot index
            int pivotIndex = partition(arr, low, high);

            // left subarray
            quickSort(arr, low, pivotIndex - 1);

            // right subarray
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    // Partition function
    public static int partition(int arr[], int low, int high) {
        int pivot = arr[high];  // last element as pivot
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                // swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // place pivot at correct position
        i++;
        int temp = arr[i];
        arr[i] = arr[high];
        arr[high] = temp;

        return i;  // pivot index
    }

    public static void main(String[] args) {
        int arr[] = {6, 3, 9, 8, 2, 5};
        quickSort(arr, 0, arr.length - 1);

        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}

/*
public class QuickSort {

    public static void quickSort(int arr[], int low, int high) {
        if (low < high) {

            // find pivot index
            int pivotIndex = partition(arr, low, high);

            // left subarray
            quickSort(arr, low, pivotIndex - 1);

            // right subarray
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    // Partition function
    public static int partition(int arr[], int low, int high) {
        int pivot = arr[high];  // last element as pivot
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                // swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // place pivot at correct position
        i++;
        int temp = arr[i];
        arr[i] = arr[high];
        arr[high] = temp;

        return i;  // pivot index
    }

    public static void main(String[] args) {
        int arr[] = {6, 3, 9, 8, 2, 5};
        quickSort(arr, 0, arr.length - 1);

        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
*/

/*
Working Example
Array: [6, 3, 9, 8, 2, 5]
Pivot = last element = 5

Partition step
[3, 2 | 5 | 9, 8, 6]

Left part: [3, 2]
Right part: [9, 8, 6]

Repeat quick sort on left and right parts.
*/