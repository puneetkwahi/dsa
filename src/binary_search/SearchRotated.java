package binary_search;

class SearchRotated {

    static int search(int[] arr, int target) {
        int i = 0;
        int j = arr.length - 1;
        ;
        while (i <= j) {
            int mid = (i + j) / 2;
            System.out.println("mid index = " + mid + " mid value =" + arr[mid]);
            if (target == arr[mid]) return mid;
            if (arr[i] <= arr[mid]) {
                System.out.println("first if :" + arr[i] + " - " + arr[mid] + " - " + arr[j]);
                if (target >= arr[i] && target < arr[mid]) j = mid - 1;
                else i = mid + 1;
            } else {
                System.out.println("second if :" + arr[i] + " - " + arr[mid] + " - " + arr[j]);
                if (target > arr[mid] && target <= arr[j]) i = mid + 1;
                else j = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
       // System.out.println("***" + search(new int[]{4, 5, 6, 7, 0, 1, 2}, 0));  // 4
        System.out.println("***" + search(new int[]{4, 5, 6, 7, 0, 1, 2}, 2));  // 6
        System.out.println("***" + search(new int[]{6, 7, 0, 1, 2, 4, 5}, 4));  // 6
      //  System.out.println("***" + search(new int[]{4, 5, 6, 7, 0, 1, 2}, 3));  // -1
      //  System.out.println("***" + search(new int[]{1}, 1));                // 0
    }
}