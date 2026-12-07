import java.util.*;

class ReverseString{
    static String reverseString(String sts){
        String str="Samir";
        String reversed="";
        for(int i = str.length() - 1; i >= 0; i--){
                System.out.print(str.charAt(i));
                reversed=reversed + str.charAt(i);
        }
        return  reversed;

    }
    public static void main(String[] args){
        reverseString("hello");
    }
}