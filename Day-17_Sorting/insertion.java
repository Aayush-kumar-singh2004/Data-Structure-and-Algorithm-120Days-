public class insertion {
      public static void insertionSort(int arr[]){
        for(int i=0; i<arr.length; i++){
            int curr= arr[i];
            int prev= i-1;
            // 
            while(prev >= 0 && arr[prev] > curr){
                arr[prev+1]=arr[prev];
                prev--;
            }
            // 
            arr[prev+1] = curr;
        }
      }

    public static void main(String args[]){
        int arr[] ={ 5, 3, 2,6};
        insertionSort(arr);
        // 
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}

/* 
// Class ka naam insertion hai
public class insertion {

    // Insertion Sort function
    // Ye function array ko ascending order me sort karta hai
    public static void insertionSort(int arr[]) {

        // Outer loop
        // i current element ko represent karta hai jisko correct position pe insert karna hai
        for (int i = 0; i < arr.length; i++) {

            // Current element jisko insert karna hai
            int curr = arr[i];

            // prev pointer jo left side ke element ko point karta hai
            int prev = i - 1;

            // Jab tak prev valid hai (>=0)
            // aur left side ka element current se bada hai
            // tab tak elements ko right side shift karte jao
            while (prev >= 0 && arr[prev] > curr) {

                // Left element ko ek position right shift karo
                arr[prev + 1] = arr[prev];

                // prev ko left move karo
                prev--;
            }

            // Correct position milne ke baad
            // current element ko insert karo
            arr[prev + 1] = curr;
        }
    }

    // Main method (Program execution yahin se start hota hai)
    public static void main(String args[]) {

        // Unsorted array
        int arr[] = {5, 3, 2, 6};

        // Insertion sort call
        insertionSort(arr);

        // Sorted array print karna
        for (int i = 0; i < arr.length; i++) {

            // Har element print
            System.out.print(arr[i] + " ");
        }
    }
}
/* 

/*
Array used (same as code)
[5, 3, 2, 6]

Insertion Sort – Dry Run Table (Ascending)
Initial State

5 3 2 6

Pass 1 (i = 1)
Step	curr	prev	Condition (arr[prev] > curr)	Action	Array State
1	3	0	5 > 3 → true	Shift 5 right	5 5 2 6
2	3	-1	prev < 0	Insert curr	3 5 2 6
Pass 2 (i = 2)
Step	curr	prev	Condition	Action	Array State
1	2	1	5 > 2 → true	Shift 5 right	3 5 5 6
2	2	0	3 > 2 → true	Shift 3 right	3 3 5 6
3	2	-1	prev < 0	Insert curr	2 3 5 6
Pass 3 (i = 3)
Step	curr	prev	Condition	Action	Array State
1	6	2	5 > 6 → false	No shift	2 3 5 6
Final Sorted Array

2 3 5 6
*/