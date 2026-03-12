package Strings;
//import java.util.*;
public class StringDemo {
    public static void main(String[] args) {
        // String a = "Hello";
        // String b = "World";
        // String c = a.concat(b);
        // System.out.println(c);

        // String firstname = "Betha";
        // String firstname = null;
        // String lastname = "Ganesh";
        // String fullname = firstname.concat(" ").concat(lastname);
        // String fullname = firstname + " " + lastname;
        // String fullname = (firstname == null ? "" : firstname) + " " + lastname;
        // String fullname = firstname + " " + lastname;
        // System.out.println(fullname);

        // String a = "Ganesh";
        // int x = 10;
        // a.concat(String.valueOf(x));
        // System.out.println(a + " " + x);

        // String a = "Good";
        // String s = a.concat(" Morning");
        // System.out.println(s);

        // Scanner sc = new Scanner(System.in);
        // String name;
        // name= sc.nextLine();
        // System.out.println(name);/

        // String a = "Hello";
        // a = "world";
        // System.out.println(a);

        //Count vowels using CharAt in Strings


        String a = "Ganesh";
        int count = 0;

        for(int i=0;i<a.length();i++){
            char ch = a.charAt(i);

            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                count++;
            }
        }
        System.out.println(count);
    }
}
