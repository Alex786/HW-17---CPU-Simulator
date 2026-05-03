/*
 * CSCI 310 - Data Structures
 * HW 17 - CPU Simulator
 * Alexander Brown
*/

import java.util.Comparator;

public class HRRComparator implements Comparator<Job> {
	@Override public int compare(Job j1, Job j2) {
		// Each job keeps track of its wait time, which is the number of time slices the job has been in the ready queue, but not executed.
		// The wait time is combined with the job's length to compute what's called the job's response ratio (see formula below).
		// In HRR scheduling, the job with the highest response ration is executed next.
		// The response ratio is defined as: response ratio = (wait time + job length) / job length
		double rr1 = (j1.getWaitTime() + j1.getLength()) / (double)j1.getLength();
        double rr2 = (j2.getWaitTime() + j2.getLength()) / (double)j2.getLength();
        return Double.compare(rr2, rr1); // Reverse order for highest first
	}
}
