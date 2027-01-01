package arrays;

import java.util.HashSet;
import java.util.Set;

public class LongestCommonPrefix {
    public static void main(String[] args) {
        /*
        Write a function to find the longest common prefix string amongst an array of strings.

        If there is no common prefix, return an empty string "".
        Example 1:

        Input: strs = ["flower","flow","flight"]
        Output: "fl"
        Example 2:

        Input: strs = ["dog","racecar","car"]
        Output: ""
        Explanation: There is no common prefix among the input strings.
         */
        String[] str1 = new String[]{"flower", "flow", "flight"};
        String[] str2 = new String[]{"dog", "racecar", "car"};
        System.out.println(longestCommonPrefix(str1));
        System.out.println(longestCommonPrefix(str2));

    }

    public static String longestCommonPrefix(String[] strs) {
        String smallestString = strs[0];
        int smallestLen = strs[0].length();
        for (String str : strs) {
            int len = str.length();
            if (len < smallestLen) {
                smallestLen = len;
                smallestString = str;
            }
        }

        for (int i = 0; i < smallestLen; i++) {
            char c = smallestString.charAt(i);
            for(String s : strs) {
                if(c != s.charAt(i)) {
                    return smallestString.substring(0, i);
                }
            }
        }
        return smallestString;
    }
}
