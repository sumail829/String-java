import java.util.*;

public class Stringtest{
    static void testString(){
        String str="Programming";
        System.out.println("Length of string is:"+ str.length());
        System.out.println("First character of  the string is:"+str.charAt(0));
        System.out.println("Last charactrer of the string is :"+ str.charAt(str.length()-1));
        for(int i=0;i<str.length();i++){
            System.out.println(str.charAt(i));
        }
    }
   public static void main(String[] args){
       testString();
    }
}