import java.util.*;

class LongestPrefix{

    static String longestCommonPrefix(String[] words){
        if(words.length==0){
            return "";
        }

        String first=words[0];

        for(int i=0;i<first.length();i++){
            char c=first.charAt(i);

            for(int j=1;j<words.length;j++){

                if(i>=words[j].length() || words[j].charAt(i)!=c){   // here 0(f)>=4(flow) || f!=f (false) then  it goes out of loop i increases
                    return first.substring(c,i);                  // when matched or true it returns first.subtring(0,2) if flower it will be fl
                }
            }
        }
        return first;
    }
    public static void main(String[] args) {

        String[] words = {"flower", "flow", "flight"};

        System.out.println(longestCommonPrefix(words));
    }
}