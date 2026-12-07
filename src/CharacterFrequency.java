import java.util.*;

class CharacterFrequency{
    static void countCharacterFrequency(String str){
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<str.length();i++){
            char c=str.charAt(i);
            map.put(c,map.getOrDefault(c,0)+1);
        }
        System.out.print(map);
    }
    public static void main(String[] args){
        countCharacterFrequency("programming");
    }
}