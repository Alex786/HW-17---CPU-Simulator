/*
 * CSCI 310 - Data Structures
 * HW 17 - CPU Simulator
 * Alexander Brown
*/

import java.util.Comparator;

public class SJFComparator implements Comparator<Job> {
    @Override public int compare(Job j1, Job j2) {
		// When each job is created, it is given the total number of CPU time slices need to complete the job.
		// In SJF scheduling, the job with the shortest length is executed next.
        return Integer.compare(j1.getLength(), j2.getLength());
    }
}