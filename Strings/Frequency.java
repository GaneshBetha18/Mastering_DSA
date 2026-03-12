package Strings;


public class Frequency {
    public static void main(String[] args) {
        // String str = "ABCDEABCDE";

        // Map<Character, Integer> map = new HashMap<>();
        // for(int i=0;i<str.length();i++){
        //     char c = str.charAt(i);
        //     map.put(c, map.getOrDefault(c,0) + 1);
        // }
        // for(Map.Entry<Character, Integer> entries : map.entrySet()){
        //     System.out.println(entries.getKey() + " " + entries.getValue());
        // }

        // String s1 = "java java python java c python";
        // String[] str = s1.split(" ");

        // Map<String, Integer> map = new HashMap<>();
        // for(int i=0;i<str.length;i++){
        //     String t = str[i];
        //     map.put(t, map.getOrDefault(t, 0)+1);
        // }

        // for(Map.Entry<String, Integer> entries : map.entrySet()){
        //     if(entries.getValue() > 1){
        //         System.out.println(entries.getKey()+ " " + entries.getValue());
        //     }
        // }

        String s = " Betha Ganesh ";
        s = s.trim();
        String word = "";

        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);

            if(c != ' '){
                word = word + c;
            }
        }
        
        System.out.println(word);
    }
}
