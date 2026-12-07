//First check whether both Strings have equal lengths.
//Count the characters using a HashMap.
//Compare the character frequencies.

import java.util.*;

class Anagram{
    static boolean anagram(String s1,String s2){
        HashMap <Character,Integer> map=new HashMap<>();
        if(s1.length()!=s2.length()){
            System.out.print("Not anagram");
            return false;
        }
        for(int i=0;i<s1.length();i++){
            char c=s1.charAt(i);
            map.put(c,map.getOrDefault(c,0)+1);


        }
        for(int i=0;i<s2.length();i++){
            char c=s2.charAt(i);
            if (!map.containsKey(c) || map.get(c) == 0) {
                return false;
            }

            map.put(c, map.get(c) - 1);

        }

        return true;
    }

    public static void main(String[] args){
        System.out.println(anagram("silent", "listen"));
        System.out.println(anagram("aabb", "abcc"));
    }
}