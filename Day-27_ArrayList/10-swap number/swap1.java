import java.util.*;
public class swap1 {
    public static void swap(ArrayList<Integer> list, int index1, int index2) {
        int temp = list.get(index1);
        list.set(index1, list.get(index2));
        list.set(index2, temp);
    }

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        int index1 = 1;
        int index2 = 3;

        System.out.println("Before Swapping: " + list);

        swap(list, index1, index2);

        System.out.println("After Swapping: " + list);
    }
}
