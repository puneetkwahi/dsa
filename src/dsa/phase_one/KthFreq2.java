package dsa.phase_one;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class KthFreq2 {
    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 1, 2, 2, 2, 2, 3};

        //[[1,1,1,1], [2,2,2,2], [3]]

        System.out.println("========================");
        System.out.println(Arrays.toString(getKthMostFreqElements(nums, 2)));
    }

    public static Integer[] getKthMostFreqElements(int[] nums, int k) {

        Map<Integer, Integer> freqMap = new HashMap<>();
        for(Integer num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        List<Integer> list = freqMap.entrySet().stream()
                .sorted(Comparator.comparing((Map.Entry<Integer, Integer> e) -> e.getValue()).reversed())
                .map(Map.Entry::getKey).toList();

        return list.subList(0, k).toArray(new Integer[0]);
    }
}
