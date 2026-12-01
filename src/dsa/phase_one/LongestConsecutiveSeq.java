package dsa.phase_one;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSeq {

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
