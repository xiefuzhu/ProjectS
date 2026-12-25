package cn.mc00;

import java.util.*;

public class FrameStore {
   public final List<Frame> frames=new ArrayList<>();
   public final Map<String,Frame> index=new HashMap<>();

    boolean add(Frame f){
        if(f==null||index.containsKey(f.getId()))return false;

        frames.add(f);
        index.put(f.getId(),f);
        return true;

    }


    Frame findById(String id){
        return index.get(id);
    }

    boolean removeById(String  id){
        Frame f=index.remove(id);
        if (f==null)return false;
        frames.remove(f);
        return true;
    }
    List<Frame> sortedByTimestamp(){
       List<Frame> temp=new ArrayList<>(frames) ;
        temp.sort(new Comparator<>(){
           @Override
           public int compare(Frame o1, Frame o2) {
               return  Long.compare(o1.getTimestampNanos(),o2.getTimestampNanos());
           }
       });

        return temp;
    }

}
