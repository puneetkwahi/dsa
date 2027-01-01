package dsa.phase_one;

import java.util.Arrays;

public class ProductOfArrayItself {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        int[] arr2 = {2, 5, 3, 1, 4, 6}; // Output: [360, 144, 240, 720, 180, 120]
        //System.out.println(Arrays.toString(productOfArr(arr)));
       // System.out.println(Arrays.toString(productOfArr2(arr)));
       // System.out.println(Arrays.toString(productOfArr3(arr)));
        System.out.println(Arrays.toString(productOfArr4(arr2)));
    }

    public static int[] productOfArr4(int[] arr) {
        int[] result = new int[arr.length];
        int[] left = new int[arr.length];
        int[] right = new int[arr.length];

        int leftProduct = 1;
        int rightProduct = 1;
        int n = arr.length;
        //{2, 5, 3, 1, 4, 6};
        for (int i = 0; i < n; i++) {
            left[i] = leftProduct;
            leftProduct *= arr[i];
        }
        for (int j = n-1; j >= 0; j--) {
            right[j] = rightProduct;
            rightProduct *= arr[j];
        }
        System.out.println("left" + Arrays.toString(left));
        System.out.println("right" + Arrays.toString(right));
        for (int k = 0; k < arr.length; k++) {
            result[k] = left[k] * right[k];
        }
        return result;
    }

    public static int[] productOfArr2(int[] arr) {
        int[] left = new int[arr.length];
        int[] right = new int[arr.length];
        int[] result = new int[arr.length];
        int product = 1;

        for (int i = 0; i < arr.length; i++) {
            left[i] = product;
            product *= arr[i];
        }
        product = 1;
        for (int j = arr.length - 1; j >= 0; j--) {
            right[j] = product;
            product *= arr[j];
        }
        for (int k = 0; k < arr.length; k++) {
            result[k] = left[k] * right[k];
        }
        return result;

    }


    public static int[] productOfArr3(int[] arr) {
        int[] left = new int[arr.length];
        int[] right = new int[arr.length];
        int[] result = new int[arr.length];
        int leftProduct = 1;
        int rightProduct = 1;

        for (int i = 0; i < arr.length; i++) {
            left[i] = leftProduct;
            leftProduct *= arr[i];
            right[arr.length - i - 1] = rightProduct;
            rightProduct *= arr[arr.length - i - 1];
        }
        for (int k = 0; k < arr.length; k++) {
            result[k] = left[k] * right[k];
        }
        return result;

    }


    static int[] productOfArr(int[] arr) {

        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            int product = 1;
            for (int j = 1; j < arr.length; j++) {
                int currentIndex = (i + j) % arr.length;
                product = product * arr[currentIndex];
                result[i] = product;
            }
        }

        return result;
    }

}
