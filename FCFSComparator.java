/*
 * CSCI 310 - Data Structures
 * HW 17 - CPU Simulator
 * Alexander Brown
*/

import java.util.Comparator;

public class FCFSComparator implements Comparator<Job> {
	// Jobs are selected from the ready queue based on when they were first created
    @Override public int compare(Job j1, Job j2) {
        return Integer.compare(j1.getStartTime(), j2.getStartTime());
    }
}