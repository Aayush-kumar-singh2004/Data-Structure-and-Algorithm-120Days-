public class largestnumber {
    public static int large( int number[] ){
        int largest = Integer.MIN_VALUE;// -infinity 
        int smallest = Integer.MAX_VALUE; // +infinity

        for(int i=0; i<number.length; i++){
            // to find largest value
            if(largest<number[i]){
                largest=number[i];
            }
            // to find samllest value
            if(smallest>number[i]){
                smallest=number[i];
            }
        }
        System.out.println("Smallest number is " + smallest);
        return largest;
    }

    public static void main(String[] args) {
        int number[]={ 1, 2, 6, 3, 5};
        System.out.println("largest number is " + large(number));

    }
}
