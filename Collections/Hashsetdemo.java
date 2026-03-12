package Collections;
import java.util.*;

public class Hashsetdemo {
    public static void main(String[] args) {
        HashSet<Integer> hs = new HashSet<>();
        hs.add(10);
        hs.add(20);
        hs.add(30);
        hs.add(10);
        hs.add(40);
        // hs.remove(20);
        // System.out.println(hs.contains(20));
        // System.out.println(hs.size());
        // System.out.println(hs.isEmpty());
        // hs.clear();
        // hs.removeAll(hs);
        // System.out.println(hs);
        // hs.addAll(hs);
        // System.out.println(hs);

        Iterator<Integer> Vk = hs.iterator();
        while(Vk.hasNext()){
            System.out.println(Vk.next());
        }
    }
}
