import java.util.*;

class NonRepeatCharacter{
    static void nonRepeat(String str){
        HashMap <Character,Integer> map=new HashMap<>();
        for(int i=0;i<str.length();i++){
            char c=str.charAt(i);

            map.put(c,map.getOrDefault(c,0)+1);

        }
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
//            System.out.println(c);
//            System.out.println(map);
            if (map.get(c) == 1) {
                System.out.println(c);
                return;
            }
        }

        System.out.println("No non-repeating character found");


    }
    public static void main(String[] args){

        nonRepeat("saais");
    }
}