package phase_two;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {

    public static void main(String[] args) {
        int[] arr = {-1, 0, 1, 2, -1, -4};
        //  System.out.println(threeSum(arr));
        int[] arr2 = {-2, -1, 0, 1, 2, 3};
        System.out.println(threeSum2(arr2));
    }

    static List<List<Integer>> threeSum2(int[] arr) {
        Arrays.sort(arr);
        System.out.print(Arrays.toString(arr));
        List<List<Integer>> triplets = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (!(i > 0 && (arr[i] == arr[i - 1]))) {
                int j = i + 1;
                int k = arr.length - 1;

                while (j < k) {
                    int sum = arr[j] + arr[k];
                    if (sum + arr[i] == 0) {
                        triplets.add(Arrays.asList(arr[i], arr[j], arr[k]));
                        j++;
                        k--;
                    } else if (sum + arr[i] > 0)
                        k--;
                    else
                        j++;
                }
            }
        }
        return triplets.stream().distinct().toList();
    }

    static List<List<Integer>> threeSum(int[] arr) {
        List<List<Integer>> tripletList = new ArrayList<>();
        Arrays.sort(arr);
        int i = 0;
        int j = i + 1;
        int k = arr.length - 1;
        while (i < j && j < k) {
            int one = arr[i];

            int needed = -one;
            while (j < k) {
                int two = arr[j];
                int three = arr[k];

                if (one + two + three == 0) {
                    List<Integer> triplet = new ArrayList<>();
                    triplet.add(one);
                    triplet.add(two);
                    triplet.add(three);
                    if (!tripletList.contains(triplet))
                        tripletList.add(triplet);
                    j++;
                    k--;
                }
                // return new int[]{arr[i], arr[j], arr[k]};

                else if (two + three < needed)
                    j++;
                else
                    k--;

            }
            i++;
            j = i + 1;
            k = arr.length - 1;

        }
        return tripletList;
    }
}
