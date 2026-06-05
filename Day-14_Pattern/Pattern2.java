public class Pattern2{
    public static void inverted_rotated_half_pyramid(int n){
        // outer-loop n=4
        for(int i=1; i<=n; i++){
            // loop for space
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            //  loop for star *
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main (String args[]){
    // call ffunction 
    inverted_rotated_half_pyramid(4);
    }
}
/*
We are talking about Row 1 (i = 1).

Code again (focus part)
for (int i = 1; i <= n; i++) {

    // space loop
    for (int j = 1; j <= n - i; j++) {
        System.out.print(" ");
    }

    // star loop
    for (int j = 1; j <= i; j++) {
        System.out.print("*");
    }

    System.out.println();
}

Step-by-step execution for Row 1 (i = 1)
Step 1: Outer loop starts
i = 1

Step 2: First inner loop (spaces)

Condition:

j <= n - i  →  j <= 4 - 1 → j <= 3


Execution:

j = 1 → print " "
j = 2 → print " "
j = 3 → print " "
j = 4 → condition fails → exit loop


At this point, output buffer contains:

"   "


Important point:
The program does NOT go to next row yet.

Step 3: Control moves to second inner loop (stars)

This is what you noticed correctly.

Now:

j <= i → j <= 1


Execution:

j = 1 → print "*"
j = 2 → condition fails → exit loop


Now output buffer becomes:

"   *"

Step 4: New line
System.out.println();


Cursor moves to next row.

Final output after Row 1
   *

Important Mental Model (Very Important)

Loops execute sequentially, not simultaneously.

So flow is:

Outer loop (row)
   → First inner loop finishes completely
       → Second inner loop starts
           → New line
*/