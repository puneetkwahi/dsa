package dsa.phase_one;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MaximumSubArray {
    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        // bruteForceMaxSubArray(arr);
        //  optimizedKadane(arr);
        System.out.println(optimizedKadane2(arr));
    }

    static int optimizedKadane2(int[] arr) {

        int maxSum = arr[0];
        int currentSum = arr[0];
        for (int i = 1; i < arr.length; i++) {
            currentSum = Math.max(arr[i], currentSum + arr[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }

    static void bruteForceMaxSubArray(int[] arr) {

        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            for (int end = arr.length - 1; end >= i; end--) {
                int sum = 0;
                List<Integer> list = new ArrayList<>();

                for (int j = i; j <= end; j++) {
                    sum = sum + arr[j];
                    list.add(arr[j]);
                }
                System.out.println(list);
                map.put(sum, list);
            }
        }


  /*      for (int i = 0; i < arr.length; i++) {
            for (int end = i; end < arr.length; end++) {
                int sum = 0;
                List<Integer> list = new ArrayList<>();

                for (int j = i; j <= end; j++) {
                    sum = sum + arr[j];
                    list.add(arr[j]);
                }
                System.out.println(list);
                map.put(sum, list);
            }
        }*/

        int maxSum = Integer.MIN_VALUE;
        for (Map.Entry<Integer, List<Integer>> entry : map.entrySet()) {
            if (entry.getKey() > maxSum) {
                maxSum = entry.getKey();
            }
        }

        System.out.println("ANSWER");
        List<Integer> integers = map.get(maxSum);
        System.out.println(integers);
    }

    static void optimizedKadane(int[] arr) {
        int maxSum = Integer.MIN_VALUE;
        int currentSum = 0;
        for (int i = 0; i < arr.length; i++) {
            currentSum = currentSum + arr[i];
            if (currentSum > maxSum) {
                maxSum = currentSum;
            }

            if (currentSum < 0) {
                currentSum = 0;
            }
        }
        System.out.println(maxSum);
    }
}
