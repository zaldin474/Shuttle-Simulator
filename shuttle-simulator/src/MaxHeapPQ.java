//----------------------------------------------------
// Title: MaxHeapPQ class
// Author: Zeineddin zidan
// ID: 99621968516
// Section: 1
// Assignment: 4
// Description: Binary heap max-priority queue for waiting shuttles.
//----------------------------------------------------
import java.util.ArrayList;


public class MaxHeapPQ {
	
    private ArrayList<Shuttle> heap;

    
    //-------------------------------------------------------
    // Summary: Constructs an empty MaxHeap-based priority queue.
    // Precondition: None.
    // Postcondition: An empty heap is initialized.
    //-------------------------------------------------------
    public MaxHeapPQ() {
        heap = new ArrayList<>();
    }

    //-------------------------------------------------------
    // Summary: Inserts a new Shuttle into the max heap.
    // Precondition: s is a valid Shuttle object.
    // Postcondition: The shuttle is added and heap property is restored.
    //-------------------------------------------------------
    public void insert(Shuttle s) {
        heap.add(s);
        siftUp(heap.size() - 1);
    }

    //-------------------------------------------------------
    // Summary: Removes and returns the Shuttle with highest priority.
    // Precondition: The heap is not empty.
    // Postcondition: The max element is removed and heap property is maintained.
    //-------------------------------------------------------
    public Shuttle extractMax() {
        if (heap.isEmpty()) return null;
        Shuttle max = heap.get(0);
        Shuttle last = heap.remove(heap.size() - 1);
        if (!heap.isEmpty()) {
            heap.set(0, last);
            siftDown(0);
        }
        return max;
    }
    
    //-------------------------------------------------------
    // Summary: Checks if the max heap is empty.
    // Precondition: None.
    // Postcondition: Returns true if the heap is empty, otherwise false.
    //-------------------------------------------------------
    public boolean isEmpty() {
        return heap.isEmpty();
    }
    
    //-------------------------------------------------------
    // Summary: Restores the max heap property by sifting up the element at index i.
    // Precondition: i is a valid index in the heap.
    // Postcondition: The heap satisfies the max-heap condition.
    //-------------------------------------------------------
    private void siftUp(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (heap.get(i).compareTo(heap.get(parent)) > 0) {
                swap(i, parent);
                i = parent;
            } else break;
        }
    }
    
    //-------------------------------------------------------
    // Summary: Restores the max heap property by sifting down the element at index i.
    // Precondition: i is a valid index in the heap.
    // Postcondition: The heap satisfies the max-heap condition.
    //-------------------------------------------------------
    private void siftDown(int i) {
        int size = heap.size();
        while (i < size) {
            int left = 2 * i + 1, right = 2 * i + 2, largest = i;
            if (left < size && heap.get(left).compareTo(heap.get(largest)) > 0) largest = left;
            if (right < size && heap.get(right).compareTo(heap.get(largest)) > 0) largest = right;
            if (largest != i) {
                swap(i, largest);
                i = largest;
            } else break;
        }
    }

    //-------------------------------------------------------
    // Summary: Swaps two elements in the heap at indices i and j.
    // Precondition: i and j are valid indices in the heap.
    // Postcondition: The elements at positions i and j are swapped.
    //-------------------------------------------------------
    private void swap(int i, int j) {
        Shuttle temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }
}
