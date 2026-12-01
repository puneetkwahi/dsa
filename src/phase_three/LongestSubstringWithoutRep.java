package phase_three;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstringWithoutRep {

    public static void main(String[] args) {
        /*
        "abcabcbb" → 3 ("abc")
        "bbbbb" → 1 ("b")
        "pwwkew" → 3 ("wke")
         */
        String str = "pwwkew";
        // System.out.println(longSubstringNoRep(str));
        System.out.println(longSubstringNoRep2(str));
    }


    static int longSubstringNoRep2(String str) {
        int maxLen = 0;
        int length = 0;
        Set<Character> set = new HashSet<>();
        int start = 0;
        for (int i = 0; i < str.length(); i++) {
            Character ch = str.charAt(i);
            if (set.contains(ch)) {
                while (set.contains(ch)) {
                    set.remove(str.charAt(start));
                    start++;
                }
            }
            set.add(ch);
            length = i - start + 1;
            maxLen = Math.max(maxLen, length);
        }
        return maxLen;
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
