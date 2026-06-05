//SWAP USING ARRAY
public class swap{
    public static void main(String args[]){
        int arr[] = {10, 20, 30, 40, 50};
         
          System.out.println("before swapping");
           for(int index=0; index<arr.length; index++){
            System.out.print(arr[index] + " ");
        }

        int firstIndex = 1;
        int secondIndex = 2;

        int temp = arr[firstIndex]; //arr[0]
        arr[firstIndex] = arr[secondIndex]; //arr[1]
        arr[secondIndex] = temp;
            System.out.println("\nAfter swapping");
        for(int index=0; index<arr.length; index++){
            System.out.print(arr[index] + " ");
        }
    }
}