package Strings;

public class Stringbuffer {
    public static void main(String[] args) {
        StringBuffer s1 = new StringBuffer();
        StringBuffer s2 = new StringBuffer("Betha");
        
        //append method
        s1.append("Hello");
        System.out.println(s1);

        //insert method
        s1.insert(0, "Hii ");
        System.out.println(s1);

        //reverse method
        s1.reverse();
        s2.append("Ganesh");
        System.out.println(s1+" "+s2);

        //replace method
        s1.replace(1,3,"bg");
        System.out.println(s1);

        //reverse method
        s1.reverse();
        System.out.println(s1);

        //delete method
        System.out.println(s1.delete(1, s1.length()));

        //capacity
        
        System.out.println(s1.capacity());
        System.out.println(s2.capacity());
        System.out.println(s2.length());
    }
}
