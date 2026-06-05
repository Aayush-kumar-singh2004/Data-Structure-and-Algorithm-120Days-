public class hollowRectangle{
     static void pattern(int totalRows, int totalCols){
        // outer loop-for rows
        for(int i=1; i<=totalRows; i++){
            // inner loops- for columns
            for(int j=1; j<=totalCols; j++){

                // condition for boundry check/cell (i,j)means (r,c)
                if( i==1 || i==totalRows || j==1 || j==totalCols){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
         System.out.println();
        }
    }
    public static void main(String args[]){
        pattern(4,5);
    }
}

//NOTE
//Let’s understand this step-by-step using matrix (i, j) visualization, exactly how examiners expect.

// We call:

// pattern(4, 5);


// So:
// totalRows = 4
// totalCols = 5

// Think of this as a matrix of 4 rows and 5 columns.

// Matrix representation (row, column)

// Each cell is identified as (i, j):

// Row 1: (1,1) (1,2) (1,3) (1,4) (1,5)
// Row 2: (2,1) (2,2) (2,3) (2,4) (2,5)
// Row 3: (3,1) (3,2) (3,3) (3,4) (3,5)
// Row 4: (4,1) (4,2) (4,3) (4,4) (4,5)

// Boundary condition you used
// if (i == 1 || i == totalRows || j == 1 || j == totalCols)


// This means:
// Top row → i == 1
// Bottom row → i == totalRows (4)
// Left column → j == 1
// Right column → j == totalCols (5)

// These positions must print *

// Let’s analyze row by row

// Row 1 (i = 1)
// All columns satisfy i == 1
// Output:

// *****


// Row 2 (i = 2)
// (2,1) → j == 1 → *
// (2,2) → inside → space
// (2,3) → inside → space
// (2,4) → inside → space
// (2,5) → j == 5 → *

// Output:

// *   *


// Row 3 (i = 3)
// Same logic as row 2
// Output:

// *   *


// Row 4 (i = 4)
// All columns satisfy i == totalRows
// Output:

// *****

// Final output shape
// *****
// *   *
// *   *
// *****

// Very important concept (Interview favorite)

// System.out.print("");
// → prints nothing
// → cursor does NOT move

// System.out.print(" ");
// → prints a space
// → cursor moves forward
// → shape is maintained

// That single space is the difference between a correct pattern and a broken pattern.