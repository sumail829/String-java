import java.util.*;

class ReverseString{
    static void reverseString(){
        String str="Samir";
        for(int i = str.length() - 1; i >= 0; i--){
                System.out.print(str.charAt(i));

        }
    }
    public static void main(String[] args){
        reverseString();
    }
}