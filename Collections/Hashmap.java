package Collections;

import java.util.*;
public class Hashmap {
    public static void main(String[] args) {
        Map<String, Integer> hm = new HashMap<>();
        hm.put("Ganesh", 100);
        hm.put("Varun", 120);
        hm.put("Lohith", 140);
        hm.put("Ajay", 115);
        System.out.println(hm.get("Ganesh"));
        // hm.remove("Ajay");
        // System.out.println(hm);

        // if(hm.containsKey("Varun")){
        //     System.out.println("Element found");
        // } else {
        //     System.out.println("Element not found");
        // }

        // if(!hm.containsKey("Sunil")){
        //     System.out.println("Element not found");
        // }

        // if(hm.containsValue(100)){
        //     System.out.println("Value found");
        // } else {
        //     System.out.println("value not found");
        // }

        // if(!hm.containsValue(99)){
        //     System.out.println("Value not found");
        // }

        // System.out.println(hm.size());

        // System.out.println(hm.isEmpty());

        // hm.clear();
        // System.out.println(hm);

        // for(String key : hm.keySet()){
        //     System.out.println(key);
        // }

        // List<Integer> values = new ArrayList<>(hm.values());
        // for(int i=0;i<values.size();i++){
        //     System.out.println(values.get(i));
        // }

        // for(Integer V : hm.values()){
        //     System.out.println(V);
        // }

        // List<String> key = new ArrayList<>(hm.keySet());
        // for(int i=0;i<key.size();i++){
        //     System.out.println(key.get(i));
        // }


        // List<Map.Entry<String, Integer>> V = new ArrayList<>(hm.entrySet());

        // for(int i=0;i<V.size();i++){
        //     System.out.println(V.get(i).getKey() + " " + V.get(i).getValue());
        // }

        // for(Map.Entry<String, Integer> vk : hm.entrySet()){
        //     System.out.println(vk.getKey() + " " + vk.getValue());
        // }
    }
}
