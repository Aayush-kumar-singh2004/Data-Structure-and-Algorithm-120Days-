import java.util.*;

public class HeapSort{

    static class Heap{
        ArrayList<Integer> arr = new ArrayList<>();

        //add function
        public void add( int data){
            //add at last index
            arr.add(data);

            //x is a child index
            int x = arr.size() -1;
            //par index
            int par = (x-1)/2; 

            //swaping jab tak child parent sai less na ho
            while( arr.get(x) < arr.get(par)){ //O(logn) 
                //swap
                int temp = arr.get(x);
                arr.set(x, arr.get(par));
                arr.set(par, temp);

                x = par;
            par = (x-1)/2;
            }

        }

        // heapify function for sorting
        public static void heapify(int arr[], int i, int size){ //O(logn)
            int left = 2*i+1;
            int right = 2*i+2;
            int maxIdx = i;

            if(left < size && arr[left]> arr[maxIdx]){
                maxIdx = left;
            }
              if(right < size && arr[right] > arr[maxIdx]){
                maxIdx = right;
        }

        if(maxIdx !=i){
            //swap
            int temp = arr[i];
            arr[i] = arr[maxIdx];
            arr[maxIdx] = temp;
            heapify(arr, maxIdx, size);
        }

    }
        //Heap Sort function
          public static void heapSort( int arr[]){
            //Step:1- Build MaxHeap
            int n = arr.length;
             for (int i = n/2; i >= 0; i--) {
                 heapify(arr, i, n);
             }
             //Step:2- push largest emelnt at end
           
            for( int i=n-1; i>0; i--){
                //Swap(largest element first with last)
                int temp = arr[0];
                arr[0] = arr[i];
                arr[i] = temp;

                //call heapify
                heapify(arr,0, i);
            }
          }

    }

    public static void main( String args[]){
        int arr[] = { 1, 4, 2, 5, 3};
        //calling heap Sort
        Heap.heapSort(arr);

        //printing sorted array
          for( int i=0; i< arr.length; i++){
          System.out.print( arr[i] + " ");;
      }
       

    }
}
