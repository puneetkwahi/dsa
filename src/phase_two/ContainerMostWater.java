package phase_two;

import java.util.Arrays;

public class ContainerMostWater {

    public static void main(String[] args) {
        int[] arr = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        //  System.out.println(containerMostWater(arr));
        System.out.println(Arrays.toString(containerMostWater2(arr)));
    }

    static int[] containerMostWater2(int[] arr) {
        int maxArea = Integer.MIN_VALUE;
        int leftLineIndex = 0, rightLineIndex = arr.length - 1;
        int i = 0;
        int j = arr.length - 1;
        while(i < j) {
            int leftHeight = arr[i];
            int rightHeight = arr[j];
            int width = j - i;
            int actualHeight = Math.min(leftHeight, rightHeight);
            int area = actualHeight * width;
            if (area > maxArea) {
                maxArea = area;
                leftLineIndex = i;
                rightLineIndex = j;
            }
            if (arr[i] < arr[j]) i++;
            else j--;

        }
        System.out.println("MaxArea = " + maxArea);
        return new int[] { leftLineIndex, rightLineIndex};
    }

    static int containerMostWater(int[] arr) {
        int maxArea = 0;
        int i = 0;
        int j = arr.length - 1;
        int currArea;
        while (i < j) {
            currArea = (j - i) * Math.min(arr[i], arr[j]);
            maxArea = Math.max(currArea, maxArea);
            System.out.println("i =" + i + " j = " + j + " min of = " + arr[i] + " and " + arr[j] + " current area = " + currArea);
            if (arr[i] < arr[j]) {
                i++;
            } else {
                j--;
            }
        }
        return maxArea;
    }

}