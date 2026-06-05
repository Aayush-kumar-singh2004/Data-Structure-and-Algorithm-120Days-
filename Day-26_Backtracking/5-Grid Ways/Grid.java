public class Grid{

  public static int gridWays(int i, int j, int n, int m){
    //base case
    if(i==n-1 && j==m-1){//condition for total cell
        return 1;
    }
    else if(i==n || j==m){
        return 0;
    }
    //recursion
    int w1=gridWays(i+1, j, n, m);
    int w2=gridWays(i, j+1, n, m);
    int total= w1+w2;
   // return w1+w2;
    return total;
  }
    public static void main(String args[]){
        int n=3;
        int m=3;
        // int n=3, m=3;
        System.out.println(gridWays(0, 0, n, m));

    }
}




/*
What This Program Does

This function counts how many ways we can go from top-left corner (0,0) to bottom-right corner (n-1,m-1)

You can move only:

👉 Right

👉 Down

📌 Given
int n = 3;
int m = 3;


So grid looks like this (3×3):

(0,0) (0,1) (0,2)
(1,0) (1,1) (1,2)
(2,0) (2,1) (2,2)


Start = (0,0)
End = (2,2)

✅ Base Conditions
if(i == n-1 && j == m-1)
    return 1;


If we reach (2,2) → 1 valid path found ✅

else if(i == n || j == m)
    return 0;


If we go outside grid → invalid path ❌

🔁 Recursive Logic

From each cell we do:

Move Down  → (i+1, j)
Move Right → (i, j+1)


Then add both results:

total = w1 + w2

🔎 FULL DRY RUN (Tree Structure)

Start:

gridWays(0,0)


It splits into:

gridWays(1,0)   +   gridWays(0,1)

🔽 LEFT SIDE: gridWays(1,0)

Splits into:

gridWays(2,0) + gridWays(1,1)

🔽 gridWays(2,0)

Splits into:

gridWays(3,0) + gridWays(2,1)


gridWays(3,0) → outside → 0 ❌

gridWays(2,1) → continue

🔽 gridWays(2,1)

Splits into:

gridWays(3,1) + gridWays(2,2)


gridWays(3,1) → outside → 0 ❌

gridWays(2,2) → reached end → 1 ✅

So:

gridWays(2,1) = 1


Then:

gridWays(2,0) = 0 + 1 = 1

🔽 gridWays(1,1)

Splits into:

gridWays(2,1) + gridWays(1,2)


We already know:

gridWays(2,1) = 1


Now find gridWays(1,2)

🔽 gridWays(1,2)

Splits into:

gridWays(2,2) + gridWays(1,3)

gridWays(2,2) → 1 ✅

gridWays(1,3) → outside → 0 ❌

So:

gridWays(1,2) = 1


Now:

gridWays(1,1) = 1 + 1 = 2


Now:

gridWays(1,0) = 1 + 2 = 3

🔼 RIGHT SIDE: gridWays(0,1)

Splits into:

gridWays(1,1) + gridWays(0,2)


We already know:

gridWays(1,1) = 2


Now find gridWays(0,2)

🔽 gridWays(0,2)

Splits into:

gridWays(1,2) + gridWays(0,3)


gridWays(1,2) = 1

gridWays(0,3) → outside → 0

So:

gridWays(0,2) = 1


Now:

gridWays(0,1) = 2 + 1 = 3

🎯 FINAL RESULT
gridWays(0,0) = 3 + 3 = 6

✅ Final Output
6

🧠 Why 6?

To go from (0,0) to (2,2):

You must move:

2 times Down

2 times Right

Total moves = 4
Ways to arrange them =

4! / (2! × 2!) = 6

📌 All Possible Paths

Down Down Right Right

Down Right Down Right

Down Right Right Down

Right Down Down Right

Right Down Right Down

Right Right Down Down

Total = 6 ✅

🔥 Important Concept

This is a classic Recursion Tree Problem

Time Complexity:

O(2^(n+m))


(very slow for large grid)
*/