package model;

public class ExecutionSlice {
    String pid;
    int start;
    int end;

    public ExecutionSlice(String pid , int start , int end){
        this.pid = pid;
        this.start = start;
        this.end = end;
    }
    public String getPid(){
        return pid;
    }

    public int getStart(){
        return start;
    }

    public int getEnd(){
        return end;
    }
}
