public class binarySearch {
    public static int searchbyBinary(int numbers[], int key){
        int start=0, end=numbers.length-1;
        //   condition
        while(start<=end){
            int mid = start + (end-start)/2;

            // comparison
            if(numbers[mid] == key){ // found
                return mid;
            }
            if(numbers[mid]<key){ // right
                start = mid+1;
            }else{//left
                end = mid-1;
            }
        }
        return-1;
    }

    public static void main(String[] args) {
        int numbers[]={2, 3, 6, 8, 10, 14};
        int key = 6;
        System.out.println("index for key : " + searchbyBinary(numbers, key));
    }
}
