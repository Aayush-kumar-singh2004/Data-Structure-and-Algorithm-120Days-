import java.util.*;
import java.util.Collections;

public class inbuiltsort2 {
      public static void insertionSort(Integer arr[]){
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
        Integer arr[] ={ 5, 3, 2,6};
        // insertionSort(arr);
        // desending
        Arrays.sort(arr, Collections.reverseOrder());
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}

