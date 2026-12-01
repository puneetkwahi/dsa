package phase_three;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstringWithoutRep {

    public static void main(String[] args) {
        String str = "pwwkew";
        System.out.println(longSubstringNoRep(str));
    }

    static int longSubstringNoRep(String str) {
        Set<Character> set = new HashSet<>();
        int length = 0;
        int end = 0; //we increment end
        int start = 0;
        int maxLength = 0;
        while (end < str.length()) {
            Character ch = str.charAt(end);
            if (!set.contains(ch)) {
                set.add(ch);
                end++;
            } else {
                while (set.contains(ch)) {
                    set.remove(str.charAt(start));
                    start++;
                }
            }
            length = end - start;
            maxLength = Math.max(length, maxLength);
        }
        return maxLength;
    }
}
