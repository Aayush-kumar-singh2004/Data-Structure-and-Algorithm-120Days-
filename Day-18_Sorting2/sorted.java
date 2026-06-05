public class sorted {

    public boolean searchMatrix(int[][] matrix, int target) {
        int row = 0;
        int col = matrix[0].length - 1;

        while (row < matrix.length && col >= 0) {
            if (matrix[row][col] == target) {
                System.out.println("Key found at (" + row + "," + col + ")");
                return true;
            } else if (matrix[row][col] > target) {
                col--;
            } else {
                row++;
            }
        }
        System.out.println("Key not found");
        return false;
    }

    public static void main(String[] args) {
        int matrix[][] = {
            {1, 4, 7, 11},
            {2, 5, 8, 12},
            {3, 6, 9, 16},
            {10, 13, 14, 17}
        };

        int target = 8;

        sorted obj = new sorted();   // object creation
        obj.searchMatrix(matrix, target);
    }
}


/*
LeetCode Problem
🔹 Search a 2D Matrix II

LeetCode #240

Problem Statement (LeetCode Style)

You are given an m × n matrix where:

• Each row is sorted in ascending order
• Each column is sorted in ascending order

Return true if the target exists in the matrix, otherwise false.

Example

Input:

matrix = [
  [1, 4, 7, 11, 15],
  [2, 5, 8, 12, 19],
  [3, 6, 9, 16, 22],
  [10,13,14,17,24],
  [18,21,23,26,30]
]
target = 5


Output:

true

Why Brute Force is Rejected ❌

Checking every element
Time → O(m × n)
LeetCode wants better than this

Optimized Idea (Staircase Search) ⭐

We use matrix properties.

Start from top-right corner.

Why top-right?
• Left side → smaller elements
• Down side → larger elements

This helps eliminate rows or columns.

Algorithm (LeetCode Explanation)

Set row = 0, col = n - 1

While row < m AND col >= 0

If matrix[row][col] == target → return true

If matrix[row][col] > target → move left (col--)

Else → move down (row++)

If loop ends → return false

Java Code (LeetCode Accepted)
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = 0;
        int col = matrix[0].length - 1;

        while (row < matrix.length && col >= 0) {
            if (matrix[row][col] == target) {
                return true;
            } 
            else if (matrix[row][col] > target) {
                col--;
            } 
            else {
                row++;
            }
        }
        return false;
    }
}

Dry Run (LeetCode Example)

Target = 5

Start → 15

15 > 5 → move left


Now → 11

11 > 5 → move left


Now → 7

7 > 5 → move left


Now → 4

4 < 5 → move down


Now → 5

FOUND ✅

Time & Space Complexity

• Time → O(m + n)
• Space → O(1)

LeetCode optimal.

Why This Passes All Test Cases?

Because at every step:
• One row or column is discarded
• Matrix remains sorted
• No extra memory used

Common LeetCode Follow-up Questions
Q1. Can we do better than O(m+n)?

👉 No, this is optimal for this condition.

Q2. Why not binary search on whole matrix?

👉 Because matrix is not globally sorted.

Q3. Difference from LeetCode #74?
#74	#240
Fully sorted matrix	Row + column sorted
Binary search	Staircase search
O(log mn)	O(m+n)
One-Line LeetCode Explanation (Memorize This)

👉 We start from the top-right corner and eliminate one row or column at each step based on comparison with the target.
*/