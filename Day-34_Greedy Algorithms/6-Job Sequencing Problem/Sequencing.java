import java.util.ArrayList;
import java.util.Collections;

public class Sequencing {

    static class Job {
        int id;
        int deadline;
        int profit;

        // Constructor
        public Job(int i, int d, int p) {
            id = i;
            deadline = d;
            profit = p;
        }
    }

    public static void main(String args[]) {

        int jobsInfo[][] = { {4, 20}, {1, 10}, {1, 40}, {1, 30} };

        ArrayList<Job> jobs = new ArrayList<>();

        // Step 1: Create Job objects
        for (int i = 0; i < jobsInfo.length; i++) {
            jobs.add(new Job(i, jobsInfo[i][0], jobsInfo[i][1]));
        }

        // Step 2: Sort jobs in descending order of profit
        Collections.sort(jobs, (a, b) -> b.profit - a.profit);

        ArrayList<Integer> seq = new ArrayList<>();
        int time = 0;

        // Step 3: Greedy selection
        for (int i = 0; i < jobs.size(); i++) {
            Job curr = jobs.get(i);

            if (curr.deadline > time) {
                seq.add(curr.id);
                time++;
            }
        }

        // Step 4: Print result
        System.out.println("Max jobs = " + seq.size());
        for (int i = 0; i < seq.size(); i++) {
            System.out.print(seq.get(i) + " ");
        }

        System.out.println();
    }
}