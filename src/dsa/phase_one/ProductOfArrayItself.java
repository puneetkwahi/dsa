package dsa.phase_one;

import java.util.Arrays;

public class ProductOfArrayItself {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        System.out.println(Arrays.toString(productOfArr(arr)));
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
