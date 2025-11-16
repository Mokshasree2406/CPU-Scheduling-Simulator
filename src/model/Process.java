package model;

public class Process {
    String pid;
    int arrivalTime;
    int burstTime;
    int priority;
    int remainingTime;

    public Process(String pid , int arrivalTime , int burstTime , int priority ){
        this.pid = pid;
        this.arrivalTime = arrivalTime;
        this.burstTime = burstTime;
        this.priority = priority;
        this.remainingTime = burstTime;
    }

    public String getPid(){
        return pid;
    }

    public int getArrivalTime(){
        return arrivalTime;
    }

    public int getBurstTime(){
        return burstTime;
    }

    public int getPriority() {
        return priority;
    }
    public int getRemainingTime(){
        return remainingTime;
    }

    public void setRemainingTime(int rt){
        remainingTime = rt;
    }

    public Process clone(){
        Process p = new Process(pid , arrivalTime , burstTime , priority);
        p.setRemainingTime(this.remainingTime);
        return p;
    }
}
