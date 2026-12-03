package programs;

import java.util.HashMap;

public class FrequencyOfEle {
    public static void main(String[] args) {
        int[]a={10,10,10,20,20,30,10,40};
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<a.length;i++){
        map.put(a[i], map.getOrDefault(a[i],0)+1);
           }
        System.out.println(map);
    }

}
