import java.io.*;
import java.util.*;

public class CPUSimulator {
    private ReadyQueue readyQueue;
    private List<Job> completedJobs;
    private List<String> commands;
    private PrintWriter output;
    private Comparator<Job> comparator;
    private int currentTime;
    private int idleTime;
    private int busyTime;
    private int continuousIdle;

    public CPUSimulator() {
        this(new SRTComparator(), null, null);
    }

    public CPUSimulator(Comparator<Job> comparator) {
        this(comparator, null, null);
    }

    public CPUSimulator(String inFileName, Comparator<Job> comparator) {
        this(comparator, inFileName, null);
    }

    public CPUSimulator(String inFileName, String outFileName, Comparator<Job> comparator) {
        this(comparator, inFileName, outFileName);
    }

    private CPUSimulator(Comparator<Job> comparator, String inFileName, String outFileName) {
        this.comparator = comparator;
        this.readyQueue = new ReadyQueue(comparator);
        this.completedJobs = new ArrayList<>();
        this.currentTime = 0;
        this.idleTime = 0;
        this.busyTime = 0;
        this.continuousIdle = 0;
        
        try {
            if (outFileName != null) {
                output = new PrintWriter(new FileWriter(outFileName));
            } else {
                output = new PrintWriter(System.out);
            }
            
            if (inFileName != null) {
                commands = readCommandsFromFile(inFileName);
            } else {
                commands = getDefaultCommands();
            }
        } catch (IOException e) {
            System.err.println("Error initializing simulator: " + e.getMessage());
        }
    }

    public void start() {
        printTitle();
        
        while (continuousIdle < 50) {
            currentTime++;
            output.println("Time slice: " + currentTime);
            
            // Process command
            String command = getNextCommand();
            output.println("   Command read: \"" + command + "\"");
            
            if (command.startsWith("add job")) {
                processAddJobCommand(command);
            }
            
            // Execute job if available
            if (!readyQueue.isEmpty()) {
                continuousIdle = 0;
                executeJob();
            } else {
                continuousIdle++;
                idleTime++;
                output.println("   Ready queue empty, nothing to execute, CPU idle for " + 
                    continuousIdle + " continuous time slices");
            }
            
            // Increment wait times for all jobs in queue
            readyQueue.incrementAllWaitTimes();
        }
        
        output.println("CPU idle for 50 time slices. Shutting down.");
        printSummary();
        output.close();
    }
    
    private void executeJob() {
        Job job = readyQueue.remove();
        output.println("   Retrieved job from ready queue: " + jobToString(job));
        
        // Execute job for one time slice
        job.setLastExecutionTime(currentTime);
        job.incrementExecutionTime();
        job.decrementRemainingTime();
        busyTime++;
        
        output.println("   Executing: " + jobToString(job));
        
        if (job.getRemainingTime() <= 0) {
            // Job completed
            job.setFinishTime(currentTime);
            completedJobs.add(job);
            output.println("   Completed: " + jobToString(job));
        } else {
            // Return to queue
            readyQueue.add(job);
            output.println("   Adding to queue: " + jobToString(job));
        }
    }
    
    private void processAddJobCommand(String command) {
        // Parse command: "add job Job_A with length 2"
        String[] parts = command.split(" ");
        String name = parts[2];
        int length = Integer.parseInt(parts[5]);
        
        Job job = new Job(name, length);
        job.setStartTime(currentTime);
        readyQueue.add(job);
        output.println("   Adding to queue: " + jobToString(job));
    }
    
    private String jobToString(Job job) {
        return String.format("[Name:%s Length:%d Execution:%d Remaining:%d Wait:%d]", 
            job.getName(), job.getLength(), job.getExecutionTime(), 
            job.getRemainingTime(), job.getWaitTime());
    }
    
    private String getNextCommand() {
        if (commands.isEmpty() || currentTime > commands.size()) {
            return "no new job this slice";
        }
        return commands.get(currentTime - 1);
    }
    
    private List<String> readCommandsFromFile(String filename) throws IOException {
        List<String> commands = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                commands.add(line.trim());
            }
        }
        return commands;
    }
    
    private List<String> getDefaultCommands() {
        return Arrays.asList(
            "no new job this slice",
            "no new job this slice",
            "add job Job_A with length 2",
            "no new job this slice",
            "no new job this slice",
            "no new job this slice",
            "no new job this slice",
            "add job Job_B with length 7",
            "no new job this slice",
            "add job Job_C with length 4"
        );
    }
    
    private void printTitle() {
        String title;
        if (comparator instanceof FCFSComparator) {
            title = "Starting CPU Simulation with First Come First Served Scheduling";
        } else if (comparator instanceof RRComparator) {
            title = "Starting CPU Simulation with Round Robin Scheduling";
        } else if (comparator instanceof SJFComparator) {
            title = "Starting CPU Simulation with Shortest Job First Scheduling";
        } else if (comparator instanceof SRTComparator) {
            title = "Starting CPU Simulation with Shortest Remaining Time Scheduling";
        } else if (comparator instanceof HRRComparator) {
            title = "Starting CPU Simulation with Highest Response Ratio Scheduling";
        } else {
            title = "Starting CPU Simulation with Unknown Scheduling";
        }
        output.println(title + "\n");
    }
    
    private void printSummary() {
        output.println("\n--- Summary ---\n");
        output.println("CPU Simulator with " + getSchedulingName());
        
        int runTime = currentTime - 50; // Subtract the 50 idle slices
        output.println("\nSimulation Run Time: " + runTime);
        output.println("CPU Idle Time: " + idleTime);
        output.println("CPU Busy Time: " + busyTime);
        output.printf("CPU Utilization: %.1f%%\n", (busyTime * 100.0 / runTime));
        
        double avgWaitTime = completedJobs.stream()
            .mapToInt(Job::getWaitTime)
            .average()
            .orElse(0.0);
        output.printf("Average Wait Time: %.1f\n", avgWaitTime);
        
        output.println("\nList of Jobs in Order of Completion");
        for (Job job : completedJobs) {
            output.println("Job " + job.getName());
            output.println("   Length: " + job.getLength());
            output.println("   Start Time: " + job.getStartTime());
            output.println("   Finish Time: " + job.getFinishTime());
            output.println("   Execution Time: " + job.getExecutionTime());
            output.println("   Wait Time: " + job.getWaitTime());
            output.printf("   Response Ratio: %.1f\n", 
                ((double)(job.getWaitTime() + job.getLength()) / job.getLength()));
            output.println();
        }
    }
    
    private String getSchedulingName() {
        if (comparator instanceof FCFSComparator) {
            return "First Come First Served Scheduling";
        } else if (comparator instanceof RRComparator) {
            return "Round Robin Scheduling";
        } else if (comparator instanceof SJFComparator) {
            return "Shortest Job First Scheduling";
        } else if (comparator instanceof SRTComparator) {
            return "Shortest Remaining Time Scheduling";
        } else if (comparator instanceof HRRComparator) {
            return "Highest Response Ratio Scheduling";
        }
        return "Unknown Scheduling";
    }
}