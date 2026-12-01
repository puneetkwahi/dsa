package dsa.phase_one;

import java.util.*;
import java.util.stream.Collectors;

public class LongestConsecutiveSeq {

    public static void main(String[] args) {
        int[] arr = {100, 4, 200, 1, 3, 2};
        //→ 4 (sequence: [1, 2, 3, 4])
        System.out.println(longestConsecutiveSeq2(arr));
    }

    public static Integer longestConsecutiveSeq2(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i< arr.length; i++) {
            int x = arr[i];
            map.put(i, x);
            if(map.containsKey(x-1) || map.containsKey(x+1)) {
                map.put(i, map.getOrDefault(x, 0) + 1);
            }
        }
        return map.entrySet().stream().max(Comparator.comparing(Map.Entry::getValue)).map(Map.Entry::getValue).orElse(null);
    }

    static void longestConsecutiveSeq(int[] arr) {

        Set<Integer> set = new HashSet<>();
        for(int num : arr) {
            set.add(num);
        }
        int max = 0;
        for(int num : set) {
            int count = 1;
            if(!set.contains(num-1)) {
                if(set.contains(num+1)) {
                    count++;
                    if(max < count)
                        max = count;
                }
            }

        }


    }
}
