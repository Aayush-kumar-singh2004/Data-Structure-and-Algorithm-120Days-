import java.util.*;

public class Fract {
    public static void main(String[] args) {

        int val[] = {60, 100, 120};
        int weight[] = {10, 20, 30};
        int W = 50;

        // 2D array -> [index, ratio]
        double ratio[][] = new double[val.length][2];

        for (int i = 0; i < val.length; i++) {
            ratio[i][0] = i; // index
            ratio[i][1] = val[i] / (double) weight[i]; // value/weight
        }

        // sort in ascending order based on ratio
        Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));

        int capacity = W;
        double finalVal = 0;

        // iterate from highest ratio (greedy)
        for (int i = ratio.length - 1; i >= 0; i--) {

            int idx = (int) ratio[i][0];

            if (capacity >= weight[idx]) {
                finalVal += val[idx];
                capacity -= weight[idx];
            } else {
                finalVal += ratio[i][1] * capacity;
                capacity = 0;
                break;
            }
        }

        System.out.println("Final value = " + finalVal);
    }
}