package phase_two;

public class TrappingRailWater {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        System.out.println(trappingRainWater(arr));
    }

    static int trappingRainWater_Old(int[] arr) {

        //calculate maxLeft and maxRight at each index
        // water = min(maxLeft, maxRight) - height[i] --> save it in water[]

        int i = 0;
        int j = i + 1;
        int k = arr.length - 1;
        int n = arr.length - 1;
        int maxLeft = arr[0];

        int[] water = new int[arr.length];
        while (i < j && j < k) {
            maxLeft = Math.max(maxLeft, arr[i]);
            int maxRight = arr[n];
            while (j < n) {
                maxRight = Math.max(maxRight, arr[j]);
                j++;
            }
            System.out.println("i = " + i + " j = " + j + " maxLeft = " + maxLeft + " maxRight =" + maxRight);
            int level = Math.min(maxLeft, maxRight) - arr[i];
            water[i] = level;
            i++;
            k--;
            j = i + 1;
        }
        int totalWater = 0;
        for (int x = 0; x < water.length; x++) {
            totalWater += water[x];
        }
        return totalWater;
    }

    static int trappingRainWater(int[] arr) {

        //calculate maxLeft and maxRight at each index
        // water = min(maxLeft, maxRight) - height[i] --> save it in water[]

        int[] maxLeft = new int[arr.length];
        maxLeft[0] = arr[0];
        for(int i = 1; i < arr.length; i++) {
            maxLeft[i] = Math.max(maxLeft[i-1], arr[i]);
        }

        int[] maxRight = new int[arr.length];
        maxRight[arr.length - 1] = arr[arr.length - 1];
        for (int i = arr.length - 2; i >= 0; i--) {
            maxRight[i] = Math.max(maxRight[i + 1], arr[i]);
        }

        int totalWater = 0;
        for (int x = 0; x < arr.length; x++) {
            totalWater += Math.max(0, Math.min(maxLeft[x], maxRight[x]) - arr[x]);
        }
        return totalWater;
    }


}
