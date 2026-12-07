import java.util.*;
//programming

// HASHMAP
class RemoveDuplicates {
    static void removeDuplicate(String str) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);

            if (!map.containsKey(c)) {
                map.put(c, 1);
                System.out.print(c);
            }
        }
    }

    public static void main(String[] args) {
        removeDuplicate("programming");
    }
}
//HashSet


//
//class RemoveDuplicateshashset {
//    static void removeDuplicate(String str) {
//        HashSet<Character> set = new HashSet<>();
//
//        for (int i = 0; i < str.length(); i++) {
//            char c = str.charAt(i);
//
//            if (!set.contains(c)) {
//                set.add(c);
//                System.out.print(c);
//            }
//        }
//    }
//
//    public static void main(String[] args) {
//        removeDuplicate("programming");
//    }
//}