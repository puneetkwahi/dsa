package binary_search;

import java.util.Arrays;

public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {-1, 0, 3, 5, 9, 12}; //target = 9  → 4
        int[] arr2 = {-1, 0, 3, 5, 9, 12}; //target = 2  → -1
        System.out.println(binarySearch(arr, 9));
        System.out.println(binarySearch(arr, 2));
    }

    static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (target == arr[mid])
                return mid;
            else if (target > arr[mid]) {
                left = mid + 1;
            } else
                right = mid - 1;
        }
        return -1;
    }

}
