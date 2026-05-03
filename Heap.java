/*
 * CSCI 310 - Data Structures
 * HW 17 - CPU Simulator
 * Alexander Brown
*/

// A generic heap that stores elements in a a generic array.

import java.util.Arrays;
import java.util.Comparator;

public class Heap<E> extends Object implements HeapInterface<E> {
	private E[] array; // A generic array to hold the elements of this heap.
	private Comparator<E> comparator; // Comparator used to determine which of two elements has a higher priority.
	private int size; // Number of elements currently in this heap.

    public Heap(Comparator<E> comparator) {
        if (comparator == null) {
            throw new IllegalArgumentException("Comparator cannot be null");
        }
        this.comparator = comparator;
        // Generic array creation
        this.array = (E[]) new Object[INITIAL_SIZE];
        this.size = 0;
    }

    @Override public void add(E element) {
        if (element == null) {
            throw new IllegalArgumentException("Null elements not allowed in heap");
        }
        ensureCapacity();
        array[size] = element;
        heapifyUp(size);
        size++;
    }

    @Override public E remove() throws EmptyHeapException {
        if (isEmpty()) {
            throw new EmptyHeapException();
        }
        E result = array[0];
        // Move last element to root and shrink
        array[0] = array[size - 1];
        array[size - 1] = null;
        size--;
        heapifyDown(0);
        return result;
    }

    @Override public int size() {
        return size;
    }

    @Override public boolean isEmpty() {
        return size == 0;
    }

    @Override public Comparator<E> comparator() {
        return comparator;
    }

    private void ensureCapacity() {
        if (size == array.length) {
            // Double the array size
            array = Arrays.copyOf(array, array.length * 2);
        }
    }

	private void heapifyUp(int index) {
        int parent = (index - 1) / 2;
        while (index > 0 && comparator.compare(array[index], array[parent]) < 0) {
            swap(index, parent);
            index = parent;
            parent = (index - 1) / 2;
        }
    }

    /**
     * Push down the element at index to restore heap property.
     */
    private void heapifyDown(int index) {
        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int smallest = index;

            if (left < size && comparator.compare(array[left], array[smallest]) < 0) {
                smallest = left;
            }
            if (right < size && comparator.compare(array[right], array[smallest]) < 0) {
                smallest = right;
            }
            if (smallest != index) {
                swap(index, smallest);
                index = smallest;
            } else {
                break;
            }
        }
    }

    /**
     * Swap elements at indices i and j.
     */
    private void swap(int i, int j) {
        E temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}
