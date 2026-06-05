import java.util.*;

public class DeletingHeap{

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

        // peek function -> get
        public int peek(){
            return arr.get(0); // index ata 0
        }

        // heapify function for remove
        private void heapify(int i){
            int left = 2*i+1;
            int right = 2*i+2;
            int minIdx = i;

            if(left < arr.size() && arr.get(minIdx) > arr.get(left)){
                minIdx = left;
            }
              if(right < arr.size() && arr.get(minIdx) > arr.get(right)){
                minIdx = right;
        }

        if(minIdx !=i){
            //swap
            int temp = arr.get(i);
            arr.set( i, arr.get(minIdx));
            arr.set( minIdx, temp);
            heapify(minIdx);
        }

    }
        //remove function
          public int remove(){
            int data = arr.get(0);// index at 0
            
            //Step-1: Swapping first and last
            int temp = arr.get(0);
            arr.set( 0, arr.get(arr.size() -1));
            arr.set(arr.size() -1, temp );

            //Step:-2: Remove last index
            arr.remove(arr.size() -1);//last index elemt remove

            //step-3: heapify
            heapify(0);
            return data;
          }

          public boolean isEmpty(){
            return arr.size() == 0;
          }

    }

    public static void main( String args[]){

        Heap h = new Heap();
        h.add(3);
        h.add(10);
        h.add(5);
        h.add(6);
        h.add(4);

        while( !h.isEmpty() ){
            System.out.println(h.peek());
            h.remove();

        }
    }
}


/*
Theory:

This is a Min Heap.

Heap property:

Parent <= Children

Operations:

Add
Insert at end
Heapify Up
Time: O(log n)
Remove
Swap root and last
Remove last
Heapify Down
Time: O(log n)
Peek
Return root element
Time: O(1)

Heap Array Representation:

For index i:

Left Child:

left=2i+1

Right Child:

right=2i+2

Parent:

parent=
2
i−1
	​

*/ 