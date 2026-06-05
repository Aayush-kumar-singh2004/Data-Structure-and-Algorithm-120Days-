public class linearSearch{
    public static int searchbylinear(int []arr, int target){
        for(int i=0; i<arr.length; i++){
            if( arr[i] == target){
                 return i; //element found
            }
        }
        return -1; //element not found
    }

    public static void main(String args[]){
        int []numbers ={ 10, 20, 30, 40, 50 };
        int target = 30;
        // return kerwa do abb
        int index =searchbylinear(numbers, target);
        if(index !=-1){
            System.out.println("Element is found at index " + index);
        }else{
            System.out.println("Element not found");
        }

}
}