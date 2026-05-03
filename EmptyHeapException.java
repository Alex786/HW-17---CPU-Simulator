/*
 * CSCI 310 - Data Structures
 * HW 17 - CPU Simulator
 * Alexander Brown
*/

// Thrown when an application attempts to remove an item from an empty heap.
public class EmptyHeapException extends RuntimeException {
	public EmptyHeapException() {
		// Default Constructor
		super("Heap is empty");
	}
	
	public EmptyHeapException(String s) {
		// Constructs an EmptyHeapException with the specified detail message
		super(s);
	}
}