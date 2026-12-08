import java.util.*;

class CompressString{
    static String compress(String str) {

        StringBuilder result = new StringBuilder();

        int i = 0;

        while (i < str.length()) {

            char current = str.charAt(i);
            int count = 0;

            // Count consecutive occurrences
            while (i < str.length() &&
                    str.charAt(i) == current) {

                count++;
                i++;
            }

            // Append character and its count
            result.append(current);
            result.append(count);
        }

        return result.toString();
    }

    public static void main(String[] args) {

        System.out.println(compress("aaabbc"));
        System.out.println(compress("aabbba"));
        System.out.println(compress("aaaa"));
    }
}