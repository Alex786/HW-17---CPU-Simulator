/*
 * CSCI 310 - Data Structures
 * HW 17 - CPU Simulator
 * Alexander Brown
*/

import java.util.Comparator;

public class SRTComparator implements Comparator<Job> {
    @Override public int compare(Job j1, Job j2) {
		// Each job keeps track of how many CPU cycles are remaining to complete that job.
		// In SRT scheduling, the job with the shortest remaining time is executed next.
        return Integer.compare(j1.getRemainingTime(), j2.getRemainingTime());
    }
}