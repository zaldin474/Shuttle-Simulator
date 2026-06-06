//----------------------------------------------------
// Title: Shuttle class
// Author: Zeineddin zidan
// ID: 99621968516
// Section: 1
// Assignment: 4
// Description: This class represents a shuttle object.
//----------------------------------------------------
public class Shuttle implements Comparable<Shuttle> {
    int id, priority, arrival, service, waitTime;

    
    //-------------------------------------------------------
    // Summary: Constructs a new Shuttle object with specified attributes.
    // Precondition: id, priority, arrival, and service are non-negative integers.
    // Postcondition: Shuttle object is initialized with waitTime set to 0.
    //-------------------------------------------------------
    public Shuttle(int id, int priority, int arrival, int service) {
        this.id = id;
        this.priority = priority;
        this.arrival = arrival;
        this.service = service;
        this.waitTime = 0;
    }

    //-------------------------------------------------------
    // Summary: Compares this shuttle with another for priority queue ordering.
    // Precondition: other is a valid Shuttle object.
    // Postcondition: Returns a negative value if this shuttle has lower priority,
    //                positive if higher, or uses arrival time to break ties.
    //-------------------------------------------------------
    @Override
    public int compareTo(Shuttle other) {
        if (this.priority != other.priority)
            return this.priority - other.priority; // Higher priority = better
        return other.arrival - this.arrival;       // Earlier arrival = better
    }

}
