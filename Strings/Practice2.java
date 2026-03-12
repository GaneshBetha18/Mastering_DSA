package Strings;
import java.util.*;
public class Practice2 {
    public static void main(String[] args) {

        //One Parameter
        // String a = "Programming";
        // System.out.println(a.substring(3));

        //Two parameter
        // String b = "Satyamnaidu";
        // System.out.println(b.substring(0,4));

        //Features of substring()
        // String s = "Naidu";
        // String sub = s.substring(2);
        // System.out.println(sub);

        //Works with String Length
        // String s = "Naidu";
        // String sub = s.substring(2,s.length());
        // System.out.println(sub);

        //Common Operations Using substring()
        
        //1️⃣ Remove First Character
        // String s = "Hello";
        // s = s.substring(1);
        // System.out.println(s);

        //2️⃣ Remove Last Character
        // String s = "Hello";
        // s = s.substring(1,s.length()-1);
        // System.out.println(s);

        //3️⃣ Extract First Half
        // String s = "BethaaGanesh";
        // s = s.substring(0,s.length()/2);
        // System.out.println(s);

        //4️⃣ Get Last 3 Characters
        // String s = "BethaGanesh";
        // s = s.substring(s.length()-3);
        // System.out.println(s);

        // String s = "I Love Ganesh";
        // String word = "";

        // for(int i=0;i<s.length();i++){
        //     char ch = s.charAt(i);
            
        //     if(ch != ' '){
        //         word += ch;
        //     } else {
        //         System.out.println(word);
        //         word = "";
        //     }
        // }
        // System.out.println(word);


        String s = "I Love Ganesh";
        List<String> words = new ArrayList<>();
        String word = "";

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            
            if(ch != ' '){
                word = word + ch;
            } else {
                words.add(word);
                word = "";
            }
        }
        words.add(word);
        System.out.print(words);
    }
}
