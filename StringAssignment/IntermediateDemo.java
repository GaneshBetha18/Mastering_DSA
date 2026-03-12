package StringAssignment;
// import java.util.*;
public class IntermediateDemo {
    public static void main(String[] args) {
        //1. Find duplicate characters in a String
        // String s1 = "bethaganesh".toLowerCase();
        // for(int i=0;i<s1.length();i++){
        //     int count = 0;
        //     for(int j=0;j<s1.length();j++){
        //         if(s1.charAt(i) == s1.charAt(j)){
        //             count++;
        //         }
        //     }
        //     if(count > 1){
        //         System.out.print(s1.charAt(i));
        //     }
        // }

        // String string = "Lovely Professional University";
        // string = string.trim().toLowerCase();
        // Map<Character, Integer> map = new HashMap<>();
        // for(int i=0;i<string.length();i++){
        //     char ch = string.charAt(i);
        //     // if(Character.isLetter(ch)){
        //     //     map.put(ch, map.getOrDefault(ch, 0) +  1);
        //     if(Character.isLetter(ch)){
        //         if(map.containsKey(ch)){
        //             map.put(ch, map.get(ch) + 1);
        //         } else {
        //             map.put(ch, 1);
        //         }
        //     }
        // }
        // for(char key : map.keySet()){
        //     if(map.get(key) > 1){
        //         System.out.print(key + " ");
        //     }
        // }

        //2. Count frequency of each character
        // String string = "Lovely Professional University";
        // String string1 = "Betha Betha".toLowerCase();

        // Map<Character, Integer> map = new HashMap<>();
        // for(int i=0;i<string1.length();i++){
        //     char ch = string1.charAt(i);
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
        //     System.out.println(key + "->" + map.get(key));
        //     System.out.println();
        // }

        //3. Check if two Strings are anagrams
        // String str1 = "listen";
        // String str2 = "silent";

        // int[] freq = new int[26];

        // if(str1.length() != str2.length()){
        //     System.out.println("Not anagrams");
        //     return;
        // }

        // for(int i=0;i<str1.length();i++){
        //     freq[str1.charAt(i) - 'a']++;
        //     freq[str2.charAt(i) - 'a']--;
        // }

        // for(int count : freq){
        //     if(count != 0){
        //         System.out.println("Not anagrams");
        //         return;
        //     }
        // }
        // System.out.println("Yes both the strings are anagrams");

        //4. Replace a character in a String
        // String string = "Betha Ganesh";
        // System.out.println(string.replace("Ganesh", "Betha"));

        //5. Remove duplicate characters
        // String string = "sdbciyweiuhiuiehiuewh ih oiaeuw iuwei";
        // Set<Character> set = new HashSet<>();

        // for(int i=0;i<string.length();i++){
        //     if(string.charAt(i) == ' '){
        //         continue;
        //     }
        //     set.add(string.charAt(i));
        // }
        // System.out.println(set);

        //6. Find first non-repeating character

        // String string = "dbsibicuicb";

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
        // for(int i=0;i<string.length();i++){
        //     char ch = string.charAt(i);
        //     if(map.get(ch) == 1){
        //         System.out.println(ch);
        //         return;
        //     }
        // }

        //7. Reverse each word in a String

        // String string = "Betha Ganesh";
        // String[] str = string.split(" ");

        // StringBuilder result = new StringBuilder();

        // for(int i=0;i<str.length;i++){
        //     StringBuilder temp = new StringBuilder(str[i]);
        //     result.append(temp.reverse());
        //     result.append(" ");
        // }
        // System.out.println(result.toString().trim());

        //8. Capitalize first letter of each word
        // String string = "lovely professional university";
        // String[] str = string.split(" ");

        // StringBuilder result = new StringBuilder();
        // for(int i=0;i<str.length;i++){
        //     result.append(str[i].substring(0,1).toUpperCase() + 
        //     str[i].substring(1)).append(" ");
        // }
        // System.out.println(result.toString().trim());

        //9.Find longest word in a sentence
        // String string = "Betha Ganesh";
        // String[] str = string.split(" ");
        // int maxlen = 0;
        // String word = "";

        // for(int i=0;i<str.length;i++){
        //     if(str[i].length()>maxlen){
        //         word = str[i];
        //         maxlen = str[i].length();
        //     }
        // }
        // System.out.println(word);

        //10.Count occurrences of a substring
        // String string = "abababa";
        // String sub = "aba";
        // int count = 0;

        // for(int i=0;i<=string.length()-sub.length();i++){
        //     if(string.substring(i, i+sub.length()).equals(sub)){
        //         count++;
        //     }
        // }
        // System.out.println(count);
    }
}
