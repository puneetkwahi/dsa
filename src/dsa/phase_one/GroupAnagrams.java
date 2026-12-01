package dsa.phase_one;

import java.util.*;

public class GroupAnagrams {
    /*
    str1 = "anagram"
    str2 = "nagaram"

    //group anagrams
    ["eat", "tea", "tan", "ate", "nat", "bat"]
     */
    public static void main(String[] args) {
        String[] strArr = {"eat", "tea", "tan", "ate", "nat", "bat"};
        // System.out.println((groupAnagrams(strArr)));
        // System.out.println("--------------");
        System.out.println(optimizedGroupedAnagrams(strArr));
    }

    public static boolean validAnagram(String str1, String str2) {

        int[] arr = new int[26];
        for (int i = 0; i < str1.length(); i++) {
            arr[str1.charAt(i) - 'a']++;
            arr[str2.charAt(i) - 'a']--;
        }
        for (int c : arr)
            if (c != 0) return false;
        return true;
    }

    public static List<List<String>> groupAnagrams(String[] strArr) {
        List<List<String>> groupedAnagrams = new ArrayList<>();
        groupedAnagrams.add(new ArrayList<>(Arrays.asList(strArr[0])));
        for (int i = 1; i < strArr.length; i++) {

            String currStr = strArr[i];
            boolean found = false;
            for (int j = 0; j < groupedAnagrams.size(); j++) {
                String existing = groupedAnagrams.get(j).get(0);
                if (validAnagram(currStr, existing)) {
                    List<String> existingGroup = groupedAnagrams.get(j);
                    existingGroup.add(currStr);
                    found = true;
                    break;
                }
            }
            if (!found) {
                List<String> anagram = new ArrayList<>();
                anagram.add(currStr);
                groupedAnagrams.add(anagram);
            }
        }
        return groupedAnagrams;
    }

    public static  List<List<String>> optimizedGroupedAnagrams(String[] strArr) {
        Map<String, List<String>> freqMap = new HashMap<>();
        for (String str : strArr) {
            int[] count = new int[26];
            for (int i = 0; i < str.length(); i++) {
                count[str.charAt(i) - 'a']++;
            }
             /*   freqMap.computeIfAbsent(String.valueOf(val), k -> new ArrayList<>())
                        .add(str);*/
            String key = Arrays.toString(count);
           /* if (freqMap.containsKey(key)) {
                List<String> group = freqMap.get(key);
                group.add(str);
            } else {
                freqMap.put(key, new ArrayList<>(Arrays.asList(str)));
            }*/
            freqMap.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }
    /*    List<List<String>> groups = new ArrayList<>();
        for(Map.Entry<String, List<String>> entry : freqMap.entrySet()) {
            groups.add(entry.getValue());
        }
        return groups;*/
        return new ArrayList<>(freqMap.values());
    }
}
