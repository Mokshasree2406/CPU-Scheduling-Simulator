package main;

import java.util.*;
import model.Process;
import model.ExecutionSlice;
import scheduler.*;
import ui.SwingGanttViewer;
import util.GanttChartPrinter;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of processes : ");
        int n = sc.nextInt();
        List<Process> processes = new ArrayList<>();
        System.out.println("Enter pId ArrivalTime BurstTime Priority : ");
        for(int i=0 ; i<n ; i++){

            String pid = sc.next();
            int arrival = sc.nextInt();
            int burst = sc.nextInt();
            int priority = sc.nextInt();

            processes.add(new Process(pid , arrival , burst , priority));
        }

        System.out.println("\nChoose scheduling algorithm:");
        System.out.println("1. FCFS");
        System.out.println("2. Round Robin");
        System.out.println("3. Priority Scheduling");
        System.out.println("4. SJF (Non-preemptive)");
        System.out.println("5. SRTF (Preemptive)");
        System.out.print("Enter choice: ");

        int choice = sc.nextInt();

        Scheduler scheduler = null;

        switch (choice) {
            case 1:
                scheduler = new FCFS();
                break;
            case 2:
                System.out.print("Enter time quantum: ");
                int tq = sc.nextInt();
                scheduler = new RoundRobin(tq);
                break;
            case 3:
                scheduler = new PriorityScheduling();
                break;
            case 4:
                scheduler = new SJF();
                break;
            case 5:
                scheduler = new SRTF();
                break;
            default:
                System.out.println("Invalid choice!");
                return;
        }

        List<ExecutionSlice> slices = scheduler.schedule(processes);

        GanttChartPrinter printer = new GanttChartPrinter();
        System.out.println("\n--- Gantt Chart ---\n");
        printer.printGantt(slices);

        System.out.println("\nLaunching Swing UI...");
        new SwingGanttViewer(slices);


        System.out.println("\n--- CSV Output ---");
        System.out.println(printer.generateCSV(slices));
    }
}