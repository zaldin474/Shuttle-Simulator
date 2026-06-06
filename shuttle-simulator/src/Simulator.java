//----------------------------------------------------
// Title: Simulator Class
// Author:Zeineddin zidan	
// ID: 99621968516
// Section: 1
// Assignment: 4
// Description: This class simulates EV shuttle charging
//              using a max-heap-based priority queue.
//              It determines the minimum number of chargers
//              needed to keep the average wait time under a
//              specified threshold using event-based simulation.
//----------------------------------------------------
import java.io.*;
import java.util.*;

public class Simulator {

    static final int MAX_AVG_WAIT = 12;  // Set your constant max average waiting time here

    static class Charger {
        int id;
        int busyUntil;

        public Charger(int id) {
            this.id = id;
            this.busyUntil = 0;
        }
    }

    static class Event {
        int time;
        Charger charger;
        Shuttle shuttle;

        public Event(int time, Charger charger, Shuttle shuttle) {
            this.time = time;
            this.charger = charger;
            this.shuttle = shuttle;
        }
    }

    //-------------------------------------------------------
    // Summary: Entry point of the program. Either simulates one file or runs batch testing.
    // Precondition: Program arguments optionally contain one filename.
    // Postcondition: Simulation results are printed for one or multiple input files.
    //-------------------------------------------------------
    public static void main(String[] args) throws IOException {
    	
        if (args.length == 1) {
            String filename = args[0];
            runSingleSimulation(filename);
        } else {
            // Batch test all 14 files named sample_input1.txt ... sample_input14.txt
            for (int i = 1; i <= 14; i++) {
                String filename = "sample_input" + i + ".txt";
                //System.out.println("=== Running " + filename + " ===");
                runSingleSimulation(filename);
                System.out.println();
            }
        }

    }

    //-------------------------------------------------------
    // Summary: Runs simulation for a single input file, increasing chargers until avg wait is acceptable.
    // Precondition: filename is a valid input file path.
    // Postcondition: Minimum charger count meeting wait threshold is determined and simulation output printed.
    //-------------------------------------------------------
    static void runSingleSimulation(String filename) throws IOException {
        List<Shuttle> shuttles = readInput(filename);

        int K = 1; // number of chargers to start with
        while (true) {
            double avgWait = runSimulation(shuttles, K, MAX_AVG_WAIT);
            if (avgWait <= MAX_AVG_WAIT) break;
            K++;
        }
    }

    //-------------------------------------------------------
    // Summary: Simulates EV charging with given number of chargers and computes average wait time.
    // Precondition: inputShuttles is a list of Shuttle objects; chargerCount >= 1; maxAvgWait >= 0.
    // Postcondition: Simulation events are printed if avg wait is acceptable; returns the average wait time.
    //-------------------------------------------------------
    static double runSimulation(List<Shuttle> inputShuttles, int chargerCount, int maxAvgWait) {
        List<Shuttle> shuttles = new ArrayList<>();
        for (Shuttle s : inputShuttles)
            shuttles.add(new Shuttle(s.id, s.priority, s.arrival, s.service));

        int N = shuttles.size();
        List<Charger> chargers = new ArrayList<>();
        for (int i = 0; i < chargerCount; i++) chargers.add(new Charger(i));

        // Ensure chargers are sorted by ID once
        chargers.sort(Comparator.comparingInt(c -> c.id));

        MaxHeapPQ waiting = new MaxHeapPQ(); // your binary heap priority queue implementation
        Map<Integer, Shuttle> busyMap = new HashMap<>();
        List<Event> timeline = new ArrayList<>();

        int currentTime = 0, shuttleIndex = 0, totalWait = 0;

        while (true) {
            // Release chargers when done
            for (Charger c : chargers) {
                Shuttle s = busyMap.get(c.id);
                if (s != null && c.busyUntil == currentTime) {
                    busyMap.remove(c.id);
                }
            }

            // Add newly arrived shuttles to waiting heap
            while (shuttleIndex < N && shuttles.get(shuttleIndex).arrival == currentTime) {
                waiting.insert(shuttles.get(shuttleIndex));
                shuttleIndex++;
            }

            // Assign waiting shuttles to free chargers in ID order
            for (Charger c : chargers) {
                if (!busyMap.containsKey(c.id) && !waiting.isEmpty()) {
                    Shuttle s = waiting.extractMax();
                    s.waitTime = currentTime - s.arrival;
                    totalWait += s.waitTime;
                    c.busyUntil = currentTime + s.service;
                    busyMap.put(c.id, s);
                    timeline.add(new Event(currentTime, c, s));
                }
            }

            if (shuttleIndex == N && waiting.isEmpty() && busyMap.isEmpty()) break;

            currentTime++;
        }

        double avgWait = (double) totalWait / N;

        if (avgWait <= maxAvgWait) {
            System.out.println("Minimum number of chargers required: " + chargerCount);
            System.out.println("Simulation with " + chargerCount + " chargers:");
            for (Event e : timeline) {
                System.out.println("Charger " + e.charger.id + " takes shuttle " + e.shuttle.id +
                        " at minute " + e.time + " (wait: " + e.shuttle.waitTime + " mins)");
            }
            System.out.printf("Average waiting time: %.1f minutes\n", avgWait);
        }

        return avgWait;
    }

    //-------------------------------------------------------
    // Summary: Reads shuttle data from an input file and constructs a list of shuttles.
    // Precondition: filename is a valid file path with proper formatting.
    // Postcondition: Returns a list of Shuttle objects parsed from the file.
    //-------------------------------------------------------
    static List<Shuttle> readInput(String filename) throws IOException {
        Scanner sc = new Scanner(new File(filename));
        int N = Integer.parseInt(sc.nextLine().trim());
        ArrayList<Shuttle> list = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            String[] parts = sc.nextLine().trim().split("\\s+");
            int id = Integer.parseInt(parts[0]);
            int priority = Integer.parseInt(parts[1]);
            int arrival = Integer.parseInt(parts[2]);
            int service = Integer.parseInt(parts[3]);
            list.add(new Shuttle(id, priority, arrival, service));
        }
        sc.close();
        return list;
    }
}