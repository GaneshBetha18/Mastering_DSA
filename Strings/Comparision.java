package Strings;

public class Comparision {
    public static void main(String[] args) {
    //     String str = "Bethaganesh";
    //     System.out.println(str.substring(0,5));
    //     System.out.println(substring(str, 0,7));
    // }
    // public static String substring(String str, int si, int ei){
    //     String substr = "";
    //     for(int i=si;i<ei;i++){
    //         substr += str.charAt(i);
    //     }
    //     return substr;


    //use new keyword
    // String s1 = new String("Hello");
    // String s2 = new String("Hello");
    // System.out.println(s1==s2);
    // System.out.println(s1.equals(s2));

    //string literal
    // String a = "Hello";
    // String b = "Hello";
    // System.out.println(a == b);

    //String methods
    //length
    // String name = "Varun Kumar";
    // System.out.println(name.length());

    //toLowercase
    // String name = "VARUN KUMAR";
    // System.out.println(name.toLowerCase());

    //touppercase
    // String name = "varun kumar";
    // System.out.println(name.toUpperCase());

    //startsWith() / endsWith()
    // String s1 = "varun";
    // System.out.println(s1.startsWith("v"));
    // System.out.println(s1.endsWith("n"));

    //charAt(index)
    // String s1 = "Ganesh";
    // System.out.println(s1.charAt(3));

    //Practice
    //Reverse String
    // String s = "hello";
    //     for(int i=s.length()-1;i>=0;i--){
    //         System.out.println(s.charAt(i));
    //     }

    //count vowels
    // String s = "education";
    // int count = 0;
    //     for(int i=0;i<s.length();i++){
    //         char ch = s.charAt(i);
    //         if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
    //             count++;
    //         }
    //     }
    //     System.out.println(count);

    //Check if first and last characters are same
    // String s = "level";
    // boolean isSame = true;
    //         if(s.charAt(0) != s.charAt(s.length()-1)){
    //             isSame = false;
    //     }
    //     System.out.println(isSame);

    // String s = "level";
    // boolean isSame = true;
    //     for(int i = 0; i < 1; i++) {   // loop runs only once
    //         if(s.charAt(0) != s.charAt(s.length() - 1)) {
    //             isSame = false;
    //             break;
    //         }
    //     }
    //     System.out.println(isSame);

    //Print only even index characters
    // String s1 = "Ganesh";
    //     for(int i=0;i<s1.length();i++){
    //         if(i % 2 == 0){
    //             System.out.println(s1.charAt(i));
    //         }
    //     }

    //tocharArray
    // String s1 = "dacb";
    // char[] arr = s1.toCharArray();

    // Arrays.sort(arr);

    // String sorted = new String(arr);
    // System.out.println(sorted);

    // String s1 = "race";
    // String s2 = "care";

    //     if(s1.length() != s2.length()){
    //         System.out.println(false);
    //     } else {
    //         char[] arr1 = s1.toCharArray();
    //         char[] arr2 = s2.toCharArray();

    //         Arrays.sort(arr1);
    //         Arrays.sort(arr2);

    //         boolean isAnagram = Arrays.equals(arr1, arr2);
    //         System.out.println(isAnagram);
    //     }
    }
}
