import java.util.*;

class LongestPalindromeSubString{
    static String longestPalindrome(String str){
        if (str == null || str.length() == 0) {
            return "";
        }

        int start = 0;
        int maxLength = 1;


        for(int i=0;i<str.length();i++){
            int len1 = expand(str, i, i);
            int len2=expand(str,i,i+1);
            int len=Math.max(len1,len2);
            if(maxLength<len){
                maxLength=len;
                start=i-(len-1) / 2;
            }
        }
        return str.substring(start,start+maxLength);

    }

    static int expand(String str,int left,int right){

        while(left>=0 && right<str.length() && str.charAt(left)==str.charAt(right)){
            left--;
            right++;

        }
        return right-left-1;
    }
    public static void main(String[] args){
       System.out.println( longestPalindrome("adbbad"));
        System.out.println(longestPalindrome("ababa"));
    }
}