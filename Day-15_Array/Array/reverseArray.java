public class reverseArray {
       public static void reverse(int numbers[] ){
        int first = 0, last = numbers.length-1;

        while(first < last ){
            // swap
            int temp = numbers[last];
            numbers[last] = numbers[first];
            numbers[first] = temp;

            first++;
            last--;
        }
       }


    public static void main(String[] args) {
        int numbers[] = { 2, 6, 8, 10};

        reverse(numbers);
        for(int i=0; i<numbers.length; i++){
            System.out.print(numbers[i]+ " ");
        }
        System.out.println();
    }
}

/*
   // Class name: reverseArray
// This class contains logic to reverse an array using two-pointer technique
public class reverseArray {

    // reverse() method
    // This method reverses the given array in-place
    // Parameter: numbers[] → array to be reversed
    public static void reverse(int numbers[]) {

        // 'first' pointer starts from the beginning of the array (index 0)
        int first = 0;

        // 'last' pointer starts from the last index of the array
        int last = numbers.length - 1;

        // Loop runs until both pointers meet
        // We use '<' to avoid double swapping
        while (first < last) {

            // Temporary variable to store last element
            int temp = numbers[last];

            // Assign first element value to last position
            numbers[last] = numbers[first];

            // Assign temp (old last value) to first position
            numbers[first] = temp;

            // Move first pointer forward
            first++;

            // Move last pointer backward
            last--;
        }
    }

    // main() method – program execution starts from here
    public static void main(String[] args) {

        // Creating an integer array
        int numbers[] = { 2, 6, 8, 10 };

        // Calling reverse() method to reverse the array
        reverse(numbers);

        // Loop to print the reversed array
        for (int i = 0; i < numbers.length; i++) {

            // Printing each element followed by space
            System.out.print(numbers[i] + " ");
        }

        // Printing new line after output
        System.out.println();
    }
}
Key Interview Points (Very Important)

• This is in-place reversal
• Uses two-pointer technique
• No extra array is used

Time Complexity
→ O(n)

Space Complexity
→ O(1)

Perfect Interview Line
“We reverse the array using two pointers by swapping elements from both ends until they meet.”
 */
/*
    Given Array

numbers = {2, 6, 8, 10}


Initial Values

first = 0
last  = 3   (numbers.length - 1)


Array indexes

Index:   0   1   2   3
Value:   2   6   8  10

Iteration 1

Condition check

first < last  →  0 < 3  ✔ true


Swap process

temp = numbers[last]  → temp = 10
numbers[last] = numbers[first] → numbers[3] = 2
numbers[first] = temp → numbers[0] = 10


Array after swap

{10, 6, 8, 2}


Update pointers

first++ → first = 1
last--  → last  = 2

Iteration 2

Condition check

first < last  →  1 < 2  ✔ true


Swap process

temp = numbers[last] → temp = 8
numbers[last] = numbers[first] → numbers[2] = 6
numbers[first] = temp → numbers[1] = 8


Array after swap

{10, 8, 6, 2}


Update pointers

first++ → first = 2
last--  → last  = 1

Iteration 3

Condition check

first < last  →  2 < 1  ❌ false


Loop stops.

Final Array (Output)
10 8 6 2

Why while(first < last)?

If we used

while(first <= last)


Middle elements would swap again → wrong result.
*/