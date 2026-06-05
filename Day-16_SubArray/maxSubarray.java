public class maxSubarray{
    public static void subArray(int numbers[]){
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for(int i=0; i<numbers.length; i++){
            int start = i;
            for(int j=i; j<numbers.length; j++){
                int end = j;
                currSum = 0;
                for(int k=start; k<=end; k++){ //print
                    //subarray sum
                    // currSum = currSum + numbers[k];
                    currSum += numbers[k];
                }
                System.out.println(currSum);
                if(maxSum < currSum){
                    maxSum = currSum;
                }
            }
        }
        System.out.println("max sum = " + maxSum);
    }
    public static void main(String args[]){
        int numbers[] = { 2,4,6,8,10};
        subArray(numbers);
    }
}

/*
  What this program does (Big Picture)

This program:
• Generates all possible subarrays
• Calculates sum of each subarray
• Prints each subarray sum
• Finds the maximum subarray sum

This is BRUTE FORCE approach.

Code Explanation (Line by Line)
public class maxSubarray {

• Class name

public static void subArray(int numbers[]) {

• Method that takes an integer array as input
• Responsible for finding max subarray sum

int currSum = 0;


• Stores sum of the current subarray

int maxSum = Integer.MIN_VALUE;

• Stores the maximum subarray sum
• Initialized with minimum possible integer
• Important for handling negative values

OUTER LOOP (Starting index)
for(int i = 0; i < numbers.length; i++) {
    int start = i;

• i decides starting index of subarray
• start stores starting point

MIDDLE LOOP (Ending index)
for(int j = i; j < numbers.length; j++) {
    int end = j;

• j decides ending index of subarray
• end stores ending point

INNER LOOP (Sum calculation)
currSum = 0;

• Reset sum for every new subarray

for(int k = start; k <= end; k++) {
    currSum += numbers[k];
}

• Loop runs from start to end
• Adds each element to currSum
• This calculates subarray sum

System.out.println(currSum);

• Prints sum of current subarray

if(maxSum < currSum) {
    maxSum = currSum;
}
• Updates maxSum if current sum is greater

After all loops finish
System.out.println("max sum = " + maxSum);

• Prints the maximum subarray sum

Dry Run (VERY IMPORTANT)

Input array:

{2, 4, 6, 8, 10}

i = 0 (start = 0)
Subarray	Sum
[2]	2
[2,4]	6
[2,4,6]	12
[2,4,6,8]	20
[2,4,6,8,10]	30

maxSum = 30

i = 1 (start = 1)
Subarray	Sum
[4]	4
[4,6]	10
[4,6,8]	18
[4,6,8,10]	28

maxSum remains = 30

i = 2 (start = 2)
Subarray	Sum
[6]	6
[6,8]	14
[6,8,10]	24
i = 3 (start = 3)
Subarray	Sum
[8]	8
[8,10]	18
i = 4 (start = 4)
Subarray	Sum
[10]	10
Final Output
max sum = 30

Time & Space Complexity (INTERVIEW)

Time Complexity

O(n³)

Space Complexity

O(1)

Why this is NOT efficient

• Recalculates same sums again and again
• Too slow for large arrays

That’s why we use:
• Prefix Sum → O(n²)
• Kadane’s Algorithm → O(n) 🔥

Interview One-Line Explanation

“This brute-force approach generates all subarrays using three loops and tracks the maximum sum.”

What you should learn from this code

• How subarrays are generated
• How max sum is tracked
• Why optimization is needed
*/