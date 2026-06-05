//using array

public class max1{
    public static void main(String[] args) {
        //using array find max number from array
        int numArray[] = {12, 45,  2, 67, -8, 23};
        int max = Integer.MIN_VALUE;

        for (int i = 0; i<numArray.length; i++) {
            if(numArray[i] > max){
                max = numArray[i];
            }
        }
        System.out.println("Maximum Array is " + max);
    }

    
}