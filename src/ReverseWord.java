import java.util.*;

class ReverseWord{
    static void reverseWord(String str){
        String[] words=str.split(" ");
        String temp="";
//
//        for(int i=0;i<words.length;i++){
//
//        }
        int left=0;
        int right=words.length-1;
        while(left<right){
            temp=words[left];
            words[left]=words[right];
            words[right]=temp;
            left++;
            right--;
        }
        System.out.println(String.join(" ", words));
    }
    public static void main(String[] args){
        reverseWord("This is a boy");
    }
}