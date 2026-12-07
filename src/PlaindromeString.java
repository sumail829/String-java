import java.util.*;

class PalindromeString {

    static boolean isPalindrome(String str) {
//        String reversed="";
//        for(int i=str.length()-1;i>=0;i--){
//             reversed=reversed+str.charAt(i);
//        }
//        if(str.equals(reversed)){
//            boolean palindrome=true;
//        }
//        else{
//            boolean palindrome=false;
//        }
//        return true;
//    }
//    public static void main(String[] args){
//        isPalindrome("MADAM");
//    }
        int n = str.length();
        int left = 0;
        int right = n - 1;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }
        return true;
    }
    public static void main(String[] args){
        System.out.print(isPalindrome("sANAM"));
    }
}