import java.util.Comparator;

public class SimulationRunner {
    public static void main(String[] args) {
        // Determine which scheduling algorithm to use based on command line arguments
        Comparator<Job> comparator = getSchedulingComparator(args);
        
        // Create the CPU simulator with appropriate parameters
        CPUSimulator simulator = createSimulator(args, comparator);
        
        // Start the simulation
        simulator.start();
    }
    
    private static Comparator<Job> getSchedulingComparator(String[] args) {
        // Default to SRT if no scheduling argument is provided
        if (args.length < 1) {
            return new SRTComparator();
        }
        
        // Determine which comparator to use based on first argument
        String scheduling = args[0].toLowerCase();
        switch (scheduling) {
            case "fcfs":
                return new FCFSComparator();
            case "rr":
                return new RRComparator();
            case "sjf":
                return new SJFComparator();
            case "srt":
                return new SRTComparator();
            case "hrr":
                return new HRRComparator();
            default:
                System.out.println("Unknown scheduling algorithm. Using SRT (Shortest Remaining Time) as default.");
                return new SRTComparator();
        }
    }
    
    private static CPUSimulator createSimulator(String[] args, Comparator<Job> comparator) {
        // Handle different combinations of command line arguments
        if (args.length >= 3) {
            // Format: scheduling inputFile outputFile
            return new CPUSimulator(args[1], args[2], comparator);
        } else if (args.length == 2) {
            // Format: scheduling inputFile
            return new CPUSimulator(args[1], comparator);
        } else if (args.length == 1) {
            // Format: scheduling
            return new CPUSimulator(comparator);
        } else {
            // No arguments - use defaults
            return new CPUSimulator();
        }
    }
}