//import java.util.*; // all pakages 
import java.util.Arrays;

public class inbuiltsort {
    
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
        // insertionSort(arr);
        // inbuilt sorting
        Arrays.sort(arr);
        // 
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}

