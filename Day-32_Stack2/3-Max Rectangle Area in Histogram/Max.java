import java.util.*; // OLD: impot

public class Max {

    // OLD: masxArea
    public static void maxArea(int arr[]) { // NEW
        int maxArea = 0;

        int nextsmallerright[] = new int[arr.length];
        int nextsmallerleft[] = new int[arr.length];

        // Next Smaller Right
        Stack<Integer> s = new Stack<>();

        for (int i = arr.length - 1; i >= 0; i--) {
            while (!s.isEmpty() && arr[s.peek()] >= arr[i]) {
                s.pop();
            }

            if (s.isEmpty()) {
                nextsmallerright[i] = arr.length;
            } else {
                nextsmallerright[i] = s.peek();
            }

            s.push(i);
        }

        // IMPORTANT: clear stack before reuse
        s = new Stack<>(); // NEW

        // Next Smaller Left
        // OLD: Stack<Integer> s=new Stack<>();
        // removed duplicate declaration

        // OLD: for(int i=0 i<arr.length; i++)
        for (int i = 0; i < arr.length; i++) { // NEW
            while (!s.isEmpty() && arr[s.peek()] >= arr[i]) {
                s.pop();
            }

            if (s.isEmpty()) {
                nextsmallerleft[i] = -1;
            } else {
                nextsmallerleft[i] = s.peek();
            }

            s.push(i);
        }

        // Calculate Area
        for (int i = 0; i < arr.length; i++) {
            int height = arr[i];

            // OLD: nextsmallerright[]-nextsmallerleft[i]-1
            int width = nextsmallerright[i] - nextsmallerleft[i] - 1; // NEW

            int currentArea = height * width;

            // OLD: currArea
            maxArea = Math.max(currentArea, maxArea); // NEW
        }

        System.out.println("Max area in histogram = " + maxArea);
    }

    public static void main(String args[]) {
        int arr[] = {2, 3}; // heights in histogram
        maxArea(arr);
    }
}