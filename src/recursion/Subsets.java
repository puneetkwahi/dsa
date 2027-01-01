package recursion;

import java.util.ArrayList;
import java.util.List;

public class Subsets {

    public static void main(String[] args) {
        // Test 1
        int[] nums1 = {1, 2, 3};
        List<List<Integer>> result1 = subsets(nums1);
        System.out.println("Test 1: " + result1);
        assert result1.size() == 8 : "Test 1 failed: expected 8 subsets, got " + result1.size();

        // Test 2
        int[] nums2 = {0};
        List<List<Integer>> result2 = subsets(nums2);
        System.out.println("Test 2: " + result2);
        assert result2.size() == 2 : "Test 2 failed: expected 2 subsets, got " + result2.size();

        // Test 3
        int[] nums3 = {1, 2};
        List<List<Integer>> result3 = subsets(nums3);
        System.out.println("Test 3: " + result3);
        assert result3.size() == 4 : "Test 3 failed: expected 4 subsets, got " + result3.size();

        // Test 4: empty-ish edge — single negative
        int[] nums4 = {-5, 3};
        List<List<Integer>> result4 = subsets(nums4);
        System.out.println("Test 4: " + result4);
        assert result4.size() == 4 : "Test 4 failed: expected 4 subsets, got " + result4.size();

        System.out.println("All tests passed!");
    }

    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();

        getSet(nums, 0, new ArrayList<>(), result);
        return result;
    }

    static void getSet(int[] nums, int start, List<Integer> list, List<List<Integer>> result) {
        result.add(new ArrayList<>(list));
        for (int i = start; i < nums.length; i++) {
            list.add(nums[i]);
            getSet(nums, i + 1, list, result);
            list.remove(list.size() - 1);
        }
    }
}
