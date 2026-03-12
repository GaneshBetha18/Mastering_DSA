package StringAssignment;

public class BasicDemo {
    public static void main(String[] args) {

        // 1. Print a String
        // String s1 = "Betha";
        // System.out.println(s1);

        // 2. Find length of a String (without using length())
        // String s1 = "Betha";
        // int count = 0;
        // char[] ch = s1.toCharArray();
        // //Enhanced loop
        // // for(char l : ch){
        // //     count++;
        // // }
        // //for loop
        // for(int i=0;i<ch.length;i++){
        //     count++;
        // }
        // System.out.println(count);

        //3. Reverse a String
        // 1st method
        // StringBuffer s1 = new StringBuffer();
        // s1.append("Ganesh");
        // s1.reverse();
        // System.out.println(s1);
        
        // 2nd Method
        // String s1 = "Ganesh";
        // String s2 = "";
        // for(int i=s1.length()-1;i>=0;i--){
        //     char c = s1.charAt(i);
        //     s2 += c;
        // }
        // System.out.println(s2);

        //3rd Method
        // String s1 = "Ganesh";
        // for(int i=s1.length()-1;i>=0;i--){
        //     System.out.print(s1.charAt(i) + " ");
        // }

        //4. Check if String is Palindrome
        // String s1 = "Madam";
        // boolean isPalindrome = false;
        // for(int i=0;i<s1.length()/2;i++){
        //     // char c = s1.charAt(i);
        //     if(s1.charAt(i) == s1.charAt(s1.length()-1-i)){
        //         isPalindrome = true;
        //         break;
        //     }
        // }
        // if(isPalindrome){
        //     System.out.println("isPalindrome");
        // } else {
        //     System.out.println("Not planidrome");
        // }

        //5. Count vowels and consonants
        // String s1 = "Betha Ganesh";
        // s1 = s1.trim().toLowerCase();
        // int vowelscount = 0;
        // int Consonantscount = 0;
        
        // for(int i=0;i<s1.length();i++){
        //     char c = s1.charAt(i);
            
        //     if(c >= 'a' && c <= 'z'){
        //         if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
        //             vowelscount++;
        //         } else {
        //             Consonantscount++;
        //         }
        //     }
        // }
        // System.out.println("Vowelscount: " + vowelscount);
        // System.out.println("consonantscount: " + Consonantscount);

        //Using contains() Method
        // String s1 = "Betha Ganesh";
        // s1 = s1.trim().toLowerCase();

        // int vowelscount = 0;
        // int consonantscount = 0;

        // String vowels = "aeiou";

        // for(int i = 0; i < s1.length(); i++){
        //     char c = s1.charAt(i);

        //     if(c >= 'a' && c <= 'z'){
        //         if(vowels.contains(String.valueOf(c))){
        //             vowelscount++;
        //         } else {
        //             consonantscount++;
        //         }
        //     }
        // }
        // System.out.println("Vowelscount: " + vowelscount);
        // System.out.println("Consonantscount: " + consonantscount);

        //6. Count number of characters
        // String s1 = "BethaGanesh";
        // int count = 0;
        // for(int i=0;i<s1.length();i++){
        //     count++;
        // }
        // System.out.println(count);

        //6. Count number of characters
        // String s1 = "I love India";
        // int count = 0;
        // String[] str = s1.split(" ");

        // for(int i=0;i<str.length;i++){
        //     count++;
        // }
        // System.out.println(count);

        //8. Convert String to uppercase & lowercase
        // String s1 = "ganesh";
        // System.out.println(s1.toUpperCase());
        // System.out.println(s1.toLowerCase());

        //9. Compare two Strings (equals vs ==)
        // String s1 = "Ganesh";
        // String s2 = "Ganesh";
        // String s3 = new String("Ganesh");

        // System.out.println(s1 == s2);
        // System.out.println(s1.equals(s3));

        //10.Remove spaces from a String
        String s1 = "I love Ganesh";
        String[] str = s1.split(" ");

        for(int i=0;i<str.length;i++){
            String c = str[i];
            System.out.print(c);
        }
    }
}