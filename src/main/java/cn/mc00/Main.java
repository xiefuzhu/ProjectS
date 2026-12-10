package cn.mc00;
public class Main {
    public static void main(String[] args) {
        Frame f1=new Frame("f1",256,256,7891);
        Frame f2=new Frame("f2",256,256,7890);
        Frame f3=new Frame("f3",256,256,7893);
        FrameStore store=new FrameStore();
        store.add(f1);
        store.add(f2);
        store.add(f3);
        store.add((new Frame("f1",1,1,1)));
        Frame result =store.findById("f91");
        if(result== null){
            System.out.println("没找到");
        }else {
            System.out.println(result);
        }
        store.removeById("f1");
        System.out.println(store.frames.size());
        store.sortedByTimestamp();
        for (int i=0;i<store.index.size();i++) {
            System.out.println(store.frames.get(i));
        }


    }
}