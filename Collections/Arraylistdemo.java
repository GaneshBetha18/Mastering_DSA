package Collections;
import java.util.*;
public class Arraylistdemo {
    public static void main(String[] args) {

        //3.add() Method
        /** List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(15);
        list.add(20);
        list.add(25);
        list.add(30);
        list.add(3,28);
        System.out.println(list); **/

        
        //2.get() method
        // List<Integer> list = new ArrayList<>();
        // list.add(10);
        // list.add(15);
        // list.add(20);
        // list.add(25);
        // list.add(30);
        // list.add(3,28);
        // System.out.println(list.get(1));
        // System.out.println(list.get(2));
        // System.out.println(list.get(3));
        // System.out.println(list.get(4));
        // System.out.println(list.get(list.size() - 1));

        // for(int i=0;i<list.size();i++){
        //     System.out.println(list.get(i));

        // for(int num : list){
        //     System.out.println(num);
        //}

        //3.set() method
        /** List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(15);
        list.add(20);
        list.add(25);
        list.add(30);
        list.add(3,28);
        list.set(2,2000);
        list.set(list.size()-1, 3000);
        System.out.println(list); **/

        //4.remove() method
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(15);
        list.add(20);
        list.add(10);
        list.add(25);
        list.add(10);
        list.add(30);
        list.add(3,28);
        list.remove(1);
        // list.remove(2);
        // list.remove(Integer.valueOf(20));
        System.out.println(list);

        //Remove all occurrences of 10

        /** while(list.contains(10)){
            list.remove(Integer.valueOf(10));
        }
        System.out.println(list); **/

        //5.size() method
        // List<Integer> list = new ArrayList<>();
        // list.add(10);
        // list.add(15);
        // list.add(20);
        // list.add(25);
        // list.add(30);
        // list.add(3,28);
        // System.out.println(list.size());

        // for(int i=0;i<list.size();i++){
        //     System.out.println(list.get(i));
        // }
        // System.out.println(list.size() - 1);

        //6.contains() method
        // List<Integer> list = new ArrayList<>();
        // list.add(10);
        // list.add(15);
        // list.add(20);
        // list.add(25);
        // list.add(30);
        // list.add(3,28);

        // if(list.contains(10)){
        // System.out.println("Found");
        // } else {
        //     System.out.println("Not found");
        // }

        //7.clear() method
        // List<Integer> list = new ArrayList<>();
        // list.add(10);
        // list.add(15);
        // list.add(20);
        // list.add(25);
        // list.add(30);
        // list.add(3,28);
        // list.clear();
        // System.out.println(list);
        // System.out.println(list.size());

        // list.add(10);
        // list.add(15);
        // list.add(20);
        // list.add(25);
        // list.add(30);
        // list.add(3,28);
        // System.out.println(list);

        //8.isEmpty() method
        // List<Integer> list = new ArrayList<>();
        // list.add(10);
        // list.add(15);
        // list.add(20);
        // list.add(25);
        // list.add(30);
        // list.add(3,28);
        // // list.clear();
        // // System.out.println(list.isEmpty());

        // if(list.isEmpty()){
        //     System.out.println("True");
        // }else{
        //     System.out.println("False");
        // }

        //9.indexOf() method
        // List<Integer> list = new ArrayList<>();
        // list.add(10);
        // list.add(15);
        // list.add(20);
        // list.add(25);
        // list.add(20);
        // list.add(30);
        // list.add(20);
        // list.add(3,28);
        // System.out.println(list.indexOf(20));
        // System.out.println(list.indexOf(50));

        // if(list.indexOf(20) != -1){
        //     System.out.println("Element found");
        // }else {
        //     System.out.println("Element not found");
        // }

        //10.lastIndexOf() method
        // List<Integer> list = new ArrayList<>();
        // list.add(10);
        // list.add(15);
        // list.add(20);
        // list.add(25);
        // list.add(30);
        // list.add(10);
        // list.add(15);
        // list.add(20);
        // list.add(25);
        // list.add(20);
        // list.add(30);
        // list.add(20);
        // list.add(3,28);
        // System.out.println(list.lastIndexOf(20));

        //print all duplicate elements
        // List<Integer> list = new ArrayList<>();
        // list.add(10);
        // list.add(15);
        // list.add(20);
        // list.add(25);
        // list.add(30);
        // list.add(10);
        // list.add(15);
        // list.add(20);
        // list.add(25);
        // list.add(20);
        // list.add(30);
        // list.add(20);

        // for(int i=0;i<list.size();i++){
        //     if(list.indexOf(list.get(i)) == i && list.lastIndexOf(list.get(i)) != i){
        //         System.out.print(list.get(i) + " ");
        //     }
        // }
    }
}
