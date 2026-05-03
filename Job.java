/*
 * CSCI 310 - Data Structures
 * HW 17 - CPU Simulator
 * Alexander Brown
*/

public class Job {
	private String name; // The name of the job
	private int length; // Total time required to execute the job
	private int startTime; // The time slice when the job first entered the simulation
	private int finishTime; // The time slice when the job finished its execution
	private int executionTime; // The number of time slices spent being executed CPU
	private int waitTime; // The number of time slices spent waiting to be executed
	private int remainingTime; // The number of time slices remaining
	private int lastExecutionTime; // Time slice when this job was last executed

	public Job(String name, int length) {
		this.name = name;
		this.length = length;
		this.startTime = 0;
		this.finishTime = 0;
		this.executionTime = 0;
		this.waitTime = 0;
		this.remainingTime = length;
	}

	public String getName() {
		// Return the name of the job.
		return this.name;
	}
	
	public int getLength() {
		// Return the total length of the job.
		return this.length;
	}
	
	public int getStartTime() {
		// Return the time slice when the job first entered the simulation.
		return this.startTime;
	}

	public void setStartTime(int time) {
		// Set the start time of the job.
		this.startTime = time;
	}
	
	public int getFinishTime() {
		// Return the time slice when the job finished its execution.
		return this.finishTime;
	}

	public void setFinishTime(int time) {
		// Set the finish time of the job.
		this.finishTime = time;
	}
	
	public int getExecutionTime() {
		// Return the number of time slices spent being executed CPU.
		return this.executionTime;
	}

	public void incrementExecutionTime() {
		// Increment the execution time by 1 time slice. This method is called when the job is being executed.
		this.executionTime++;
	}
	
	public int getWaitTime() {
		// Return the number of time slices spent waiting to be executed.
		return this.waitTime;
	}

	public int getRemainingTime() {
		// Return the number of time slices remaining for the job.
		return this.remainingTime;
	}

	public void decrementRemainingTime() {
		// Decrement the remaining time by 1 time slice. This method is called when the job is being executed.
		this.remainingTime--;
	}

	public int getLastExecutionTime() {
		// Return the time slice when this job was last executed.
        return this.lastExecutionTime;
    }
    
    public void setLastExecutionTime(int time) {
		// Set the last execution time of the job.
        this.lastExecutionTime = time;
    }

	public void incrementWaitTime() {
		// Increment the wait time by 1 time slice. This method is called when the job is not being executed.
		this.waitTime++;
	}
}
