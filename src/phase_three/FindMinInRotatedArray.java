package phase_three;

import java.lang.reflect.Method;

public class FindMinInRotatedArray {
    public static void main(String[] args) throws Exception {

        int[] arr1 = {3, 4, 5, 1, 2};
        int[] arr2 = {1, 2, 3, 4, 5};
        System.out.println(findMinInRotatedArray(arr1));
        System.out.println(findMinInRotatedArray(arr2));
        System.out.println(optimizedFindMinInRotatedArray(arr1));

        System.out.println();
    }
    static int findMinInRotatedArray(int[] arr) {

        int min = arr[0];
        for (int i = 0; i < arr.length-1; i++) {
            if(arr[i + 1] < arr[i]) {
                min = arr[i+1];
            }
        }
        return min;
    }

    static int optimizedFindMinInRotatedArray(int[] arr) {

        int left = 0;
        int right = arr.length - 1;
        int mid;
        while(left < right) {
            mid = (left + right)/2;

            if(arr[mid] > arr[right]) {
                left = mid + 1;
            } else if(arr[mid] < arr[right]) {
                right = mid;
            }
        }

        return arr[left];
    }
}
