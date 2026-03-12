package StringAssignment;
// import java.util.*;
public class AdvanceDemo {
    public static void main(String[] args) {
        //1. Check if String contains only digits
        // String string = "9160861215b";
        // int i = 0;
        // while(i<string.length()){
        //     if(!Character.isDigit(string.charAt(i))){
        //         System.out.println("false");
        //         return;
        //     }
        //     i++;
        // }
        // System.out.println("true");

        // String string = "9160861215";

        // for(int i=0;i<string.length();i++){
        //     char ch = string.charAt(i);

        //     if(ch < '0' || ch > '9'){
        //         System.out.println("not only digits");
        //         return;
        //     }
        // }
        // System.out.println("Only digits");

        //2. Remove special characters
        // String string = "jhdjbhihab@#$%^*&^jbdckj";
        // StringBuilder sBuilder = new StringBuilder();

        // for(int i=0;i<string.length();i++){
        //     if(Character.isAlphabetic(string.charAt(i)) || Character.isDigit(string.charAt(i))){
        //         sBuilder.append(string.charAt(i));
        //     }
        // }
        // System.out.println(sBuilder.toString());

        //3. Check if String is rotation of another String
        // String str1 = "abcd";
        // String str2 = "cdab";

        // if(str1.length() != str2.length()){
        //     System.out.print("Not rotation");
        //     return;
        // }

        // String temp = str1 + str1;
        // if(temp.contains(str2)){
        //     System.out.println("yes, it's rotation");
        // } else {
        //     System.out.println("Not Rotation");
        // }

        //6. Compress a String (aabbb → a2b3)
        // String string = "abab";
        // StringBuilder result = new StringBuilder();
        // int count = 1;

        // for(int i=1;i<string.length();i++){
        //     if(string.charAt(i) == string.charAt(i-1)){
        //         count++;
        //     } else {
        //         result.append(string.charAt(i-1)).append(count);
        //         count = 1;
        //     }
        // }
        // result.append(string.charAt(string.length()-1)).append(count);
        // System.out.println("Compressed String: " + result);

        // String string = "abab";
        // Map<Character, Integer> map = new HashMap<>();

        // for(int i=0;i<string.length();i++){
        //     char ch = string.charAt(i);

        //     if(ch == ' '){
        //         continue;
        //     }

        //     if(Character.isLetter(ch)){
        //         if(map.containsKey(ch)){
        //             map.put(ch, map.get(ch) + 1);
        //         } else {
        //             map.put(ch, 1);
        //         }
        //     }
        // }
        // for(char key : map.keySet()){
        //     System.out.print(key + "" + map.get(key));
        // }
        
        //7. Find maximum occurring character
        // String string = "a bb ccc dddd eeeee";
        // Map<Character, Integer> map = new HashMap<>();

        // for(int i=0;i<string.length();i++){
        //     char ch = string.charAt(i);

        //     if(ch == ' '){
        //         continue;
        //     }
        //     if(Character.isLetter(ch)){
        //         if(map.containsKey(ch)){
        //             map.put(ch, map.get(ch) + 1);
        //         } else {
        //             map.put(ch, 1);
        //         }
        //     }
        // }

        // int maxcount = 0;
        // char ch = ' ';

        // for(char key : map.keySet()){
        //     if(map.get(key) > maxcount){
        //         maxcount = map.get(key);
        //         ch = key;
        //     }
        // }
        // System.out.println(ch + "->" + maxcount);

        //8. Convert String to Integer without parseInt()
        // String string = "12345";
        // int result = 0;
        // for(int i=0;i<string.length();i++){
        //     char ch = string.charAt(i);

        //     int digit = ch - '0';
        //     result = result * 10 + digit;
        // }
        // System.out.println(result);
        // System.out.println(Integer.parseInt(string));

        // String string = "12345";
        // int num = 0;
        // for(int i=0;i<string.length();i++){
        //     num = num*10+(string.charAt(i)-'0');
        // }
        // System.out.println(num);

        //9. Split String without using split()
        // String string = "Java is very powerful lang";
        // StringBuilder sBuilder = new StringBuilder();

        // for(int i=0;i<string.length();i++){
        //     char ch = string.charAt(i);

        //     if(ch != ' '){
        //         sBuilder.append(ch);
        //     } else {
        //         System.out.println(sBuilder.toString());
        //         sBuilder.setLength(0);
        //     }
        // }
        // System.out.print(sBuilder.toString() + " ");

        //10. Toggle case of each character
        // String string = "Betha Ganesh";
        // StringBuilder sBuilder = new StringBuilder();
        
        // for(int i=0;i<string.length();i++){
        //     char ch = string.charAt(i);

        //     if(Character.isUpperCase(ch)){
        //         sBuilder.append(Character.toLowerCase(ch));
        //     } else if(Character.isLowerCase(ch)){
        //         sBuilder.append(Character.toUpperCase(ch));
        //     } else {
        //         sBuilder.append(ch);
        //     }
        // }
        // System.out.println("Toggled String: " + sBuilder.toString());

        String str = "BETHA GANESH";
        StringBuilder result = new StringBuilder();

        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            
            if(ch >= 'A' && ch <= 'Z'){
                result.append((char)(ch + 32));
            } else if(ch >= 'a' && ch <= 'z') {
                result.append((char)(ch - 32));
            } else {
                result.append(ch);
            }
        }
        System.out.println(result);
    }
}
