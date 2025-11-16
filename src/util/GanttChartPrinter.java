package util;

import model.ExecutionSlice;
import java.util.*;

public class GanttChartPrinter {

    // Print ASCII Gantt Chart in console
    public void printGantt(List<ExecutionSlice> slices) {

        if (slices == null || slices.isEmpty()) {
            System.out.println("No execution slices to display.");
            return;
        }

        // Find max end time
        int maxEnd = 0;
        for (ExecutionSlice s : slices) {
            maxEnd = Math.max(maxEnd, s.getEnd());
        }

        // Collect unique PIDs
        Set<String> pidSet = new LinkedHashSet<>();
        for (ExecutionSlice s : slices) {
            pidSet.add(s.getPid());
        }

        // ----- Print timeline -----
        System.out.print("Time : ");
        for (int t = 0; t <= maxEnd; t++) {
            System.out.printf("%3d", t);
        }
        System.out.println();

        // ----- Print chart row per process -----
        for (String pid : pidSet) {
            System.out.printf("%-6s", pid + ":");

            // For each time unit, check if process was running
            for (int t = 0; t < maxEnd; t++) {
                boolean running = false;

                for (ExecutionSlice s : slices) {
                    if (s.getPid().equals(pid) &&
                            s.getStart() <= t &&
                            t < s.getEnd()) {
                        running = true;
                        break;
                    }
                }

                System.out.print(running ? "  #" : "   ");
            }
            System.out.println();
        }

        // Print slice summary
        System.out.println("\nExecution order:");
        for (ExecutionSlice s : slices) {
            System.out.println(s.getPid() + " ran from " + s.getStart() + " to " + s.getEnd());
        }
    }


    // CSV Output
    public String generateCSV(List<ExecutionSlice> slices) {
        StringBuilder sb = new StringBuilder();
        sb.append("pid,start,end\n");

        for (ExecutionSlice s : slices) {
            sb.append(s.getPid()).append(",")
                    .append(s.getStart()).append(",")
                    .append(s.getEnd()).append("\n");
        }

        return sb.toString();
    }
}
