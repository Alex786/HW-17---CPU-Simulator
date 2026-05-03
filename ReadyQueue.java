import java.util.Comparator;

public class ReadyQueue extends Heap<Job> {
    public ReadyQueue(Comparator<Job> comparator) {
        super(comparator);
    }
    
	public void incrementAllWaitTimes() {
		// Temporary array to hold jobs
		Job[] jobs = new Job[size()];
		int count = 0;
		
		// Remove all jobs and store them
		while (!isEmpty()) {
			Job job = remove();
			job.incrementWaitTime();
			jobs[count++] = job;
		}
		
		// Add all jobs back to the heap
		for (Job job : jobs) {
			if (job != null) {
				add(job);
			}
		}
	}
}