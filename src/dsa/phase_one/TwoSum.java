package dsa.phase_one;

import java.util.*;

public class TwoSum {
    public static void main(String[] args) {
        /*
        Input:
        nums = [2, 7, 11, 15]
        target = 9

        Expected Output:
        [0, 1]
         */
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        //  System.out.println(Arrays.toString(returnIndexesTwoSum2(nums, target)));
        //  System.out.println(Arrays.toString(returnIndexesTwoSum(nums, target)));

        int[] nums2 = {-5, -2, 7, 10};
        int target2 = 5;
        // System.out.println(Arrays.toString(returnIndexesTwoSum(nums2, target2)));

        int[] nums3 = {-10, 5, 2, 8, -3};
        int target3 = -5;
        //  System.out.println(Arrays.toString(returnIndexesTwoSum(nums3, target3)));
        System.out.println(Arrays.toString(twoSumAgain(nums, target)));
        System.out.println(Arrays.toString(twoSumAgain(nums2, target2)));
        System.out.println(Arrays.toString(twoSumAgain(nums3, target3)));
        int[] nums4 = {3, 2, 4};
        int target4 = 6;
        System.out.println(Arrays.toString(twoSumAgain(nums4, target4)));

    }

    public static int[] returnIndexesTwoSum2(int[] nums, int target) {
        int[] indexes = new int[2];
        int needed;
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            needed = target - nums[i];
            if (set.contains(needed)) {
                return new int[]{needed, nums[i]};
            }
            set.add(nums[i]);
        }

        return indexes;
    }

    public static int[] returnIndexesTwoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        int needed;
        for (int i = 0; i < nums.length; i++) {
            needed = target - nums[i];
            if (map.containsKey(needed)) {
                return new int[]{map.get(needed), i};
            }
            map.put(nums[i], i);
        }
        return new int[]{};
    }

    public static int[] twoSumAgain(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();


        for (int i = 0; i < nums.length; i++) {
            int needed = target - nums[i];
            if (map.containsKey(needed)) {
                return new int[]{i, map.get(needed)};
            }
            map.put(nums[i], i);
        }
        return new int[]{};
    }


}
