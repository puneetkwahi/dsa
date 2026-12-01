package phase_two;

import java.util.Arrays;

public class TwoSum_2 {
    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int[] arr2 = {1, 2, 3, 4, 5};
        int[] arr3 = {-4, -1, 0, 3, 10};
/*        System.out.println(Arrays.toString(getIndexesTwoSum(arr, 9)));
        System.out.println(Arrays.toString(getIndexesTwoSum(arr, 18)));
        System.out.println(Arrays.toString(getIndexesTwoSum(arr2, 9)));
        System.out.println(Arrays.toString(getIndexesTwoSum(arr3, -4)));*/
        System.out.println(Arrays.toString(getIndexesTwoSum2(arr, 9)));
    }

    static int[] getIndexesTwoSum2(int[] arr, int target) {
        int i = 0;
        int j = arr.length - 1;
        while (i < j) {
            int sum = arr[i] + arr[j];
            if(sum == target)
                return new int[] {i, j};
            else if (sum > target)
                j--;
            else
                i++;
        }
        return new int[0];
    }

    static int[] getIndexesTwoSum(int[] arr, int target) {

        int i = 0;
        int j = arr.length - 1;
        while (i < j) {
            int sum = arr[i] + arr[j];
            if (sum == target)
                return new int[]{i, j};
            else if (sum < target)
                i++;
            else
                j--;
        }
        return new int[0];
    }
}
