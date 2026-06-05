import java.util.*;
/*
 // peek function -> get
        public int peek(){
            return arr.get(0); // index ata 0
        }
*/

public class HeapPeek{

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
            }
        }

        // peek function -> get
        public int peek(){
            return arr.get(0); // index ata 0
        }
        
    }
    public static void main( String args[]){

    }
}
