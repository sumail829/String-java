import java.util.*;
// abcabcbb
class LongestSubString{
    static int subString(String str){
        HashSet <Character> set=new HashSet<>();
        int left = 0;
        int maxLength = 0;

        for(int i=0;i<str.length();i++){
            char c=str.charAt(i);

            while (set.contains(c)) {
                set.remove(str.charAt(left));
                left++;
            }
            set.add(c);
            System.out.println(set);
            int currentLength = i- left + 1;
//            System.out.println(currentLength);
            maxLength = Math.max(maxLength, currentLength);
//                System.out.println(maxLength);

        }

        return maxLength;
    }
    public static void main(String[] args){
        System.out.println(subString("abcabcbb"));
    }
}