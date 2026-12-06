package binary_search;

public class FindMinInRotatedArray {
    static int findMin(int[] arr) {
        int i = 0;
        int j = arr.length - 1;
        while (i < j) {
            int mid = (i+j)/2;
            if(arr[mid] > arr[j]) i = mid + 1;
            else j = mid;
        }
        return arr[i];
    }

    public static void main(String[] args) {
        System.out.println("***" + findMin(new int[]{6, 7, 0, 1, 2, 4, 5}));  // 0
        System.out.println("***" + findMin(new int[]{3, 4, 5, 1, 2}));  // 1
        System.out.println("***" + findMin(new int[]{4, 5, 6, 7, 0, 1, 2}));  // 0
        System.out.println("***" + findMin(new int[]{11, 13, 15, 17}));  // 11


    }
}
