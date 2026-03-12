package Collections;
import java.util.*;
public class Practice {
    public static void main(String[] args) {
        // int[] arr = {1,2,3,4,1,2};
        // HashSet<Integer> virat = new HashSet<>();
        // for(int i=0;i<arr.length;i++){
        //     virat.add(arr[i]);
        // }
        // System.out.println(virat);

        // HashSet<Integer> SetA = new HashSet<>(Arrays.asList(10,20,30,40,50,60,70));
        // HashSet<Integer> SetB = new HashSet<>(Arrays.asList(10,20,30,40,55,65,75));
        // SetB.retainAll(SetA);
        // System.out.println(SetB);

        // HashSet<Integer> SetA = new HashSet<>(Arrays.asList(10,20,30,40,50,60,70));
        // System.out.println(SetA.contains(20));

        int[] arr = {10,11,20,21,30,31,40,41,50,51,60};

        Set<Integer> hs = new HashSet<>();
        for(int i=0;i<arr.length;i++){
            hs.add(arr[i]);
        }
        System.out.println(hs);
        Iterator<Integer> it = hs.iterator();
        while(it.hasNext()){
            int x = it.next();
            if(x % 2 == 0){
                it.remove();
            }
        }
        System.out.println(hs);
    }
}
