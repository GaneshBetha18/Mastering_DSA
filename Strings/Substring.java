package Strings;

public class Substring {
    public static String substring(String a,int si,int ei){
        String b = "";
        for(int i=si;i<ei;i++){
            b += a.charAt(i); 
        }
        return b;
    }
    public static void main(String[] args) {
        String a = "Ganesh";
        System.out.println(a.substring(1,a.length()-1));
    } 
}
