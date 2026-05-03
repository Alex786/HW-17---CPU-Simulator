/*
 * CSCI 310 - Data Structures
 * HW 17 - CPU Simulator
 * Alexander Brown
*/

import java.util.Comparator;

public class RRComparator implements Comparator<Job> {
    @Override
    public int compare(Job j1, Job j2) {
        // Jobs that were executed earlier (smaller lastExecutionTime) should come first
        return Integer.compare(j1.getLastExecutionTime(), j2.getLastExecutionTime());
    }
}