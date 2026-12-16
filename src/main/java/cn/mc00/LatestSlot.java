package cn.mc00;

public class LatestSlot <T>{

    private T pending ;
    private int droppedCount ;
    private boolean closed;
   public synchronized void offer(T item){
        if(pending!=null){

            droppedCount++;}
            pending=item;
            notifyAll();
    }
    public synchronized T take() throws InterruptedException{
        while (pending==null&&!closed) wait();
        if(closed&&pending==null)return  null;
        T item=pending;
        pending=null;
        return item;
    }
    public synchronized  void close(){
        closed=true;
        notifyAll();
    }
    public synchronized int getDroppedCount(){
        return droppedCount;
    }
    public synchronized int getRemainingCount(){
        return pending==null ? 0 : 1 ;
    }

    public boolean isClosed() {
        return closed;
    }
}
