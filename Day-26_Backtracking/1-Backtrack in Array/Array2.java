public class Array2{
    public static void changeArr(int arr[], int index,int val){
        //base case
         if(index==arr.length){
            printArr(arr);
            return;
         }
        //recursion call
          arr[index] = val; //forwrad step
         changeArr(arr, index+1, val+1);
        //backtracking
        arr[index] = arr[index]-2;//undo
    }
    //print array
public static void printArr(int arr[]){
    for(int i=0; i<arr.length; i++){
        System.out.print(arr[i]+ " ");
    }
    System.out.println();
}
   //main class/method/function
    public static void main(String args[]){
      int arr[] = new int[10];
      
      changeArr(arr, 0, 2);
      printArr(arr);
    }
}

/*
🧠 What This Program Does

This program demonstrates:

• Recursion
• Backtracking
• How array values change during recursion

🔹 Step 1: main() Method
int arr[] = new int[5];


Creates an array of size 5.

Initial array:

[0, 0, 0, 0, 0]


Then:

changeArr(arr, 0, 1);


We start recursion from:

index = 0

value = 1

🔹 Step 2: changeArr() Method
🔸 Base Case
if(i == arr.length){
    printArr(arr);
    return;
}


When index becomes 5 (array length), recursion stops.

At that moment, the array is printed.

🔸 Recursive Step
arr[i] = val;
changeArr(arr, i+1, val+1);


This means:

Put value in current index

Move to next index

Increase value

So array fills like this:

[1, 2, 3, 4, 5]

🔸 Backtracking Step
arr[i] = arr[i] - 2;


After recursion returns, this line runs.

It modifies the array while coming back.

This is called backtracking — undoing changes.

🔄 Flow of Execution
🔹 First Phase (Going Down Recursion)

Array becomes:

[1, 2, 3, 4, 5]


Then base case prints:

1 2 3 4 5

🔹 Second Phase (Coming Back – Backtracking)

Each element reduces by 2:

5 → 3
4 → 2
3 → 1
2 → 0
1 → -1


Final array becomes:

[-1, 0, 1, 2, 3]

🔹 Final Print in main()
printArr(arr);


Now prints:

-1 0 1 2 3

📌 Final Output
1 2 3 4 5
-1 0 1 2 3

🎯 Important Concepts You Learned
1️⃣ Recursion

Function calling itself with updated parameters.

2️⃣ Base Case

Stops infinite recursion.

3️⃣ Backtracking

Undoing changes after recursive call returns.

Structure:

Do work
Recursive call
Undo work
*/