package phase_three;

public class MaxProfit {

    public static void main(String[] args) {
        int[] arr = {7, 6, 3, 5, 1, 11};//output - 10
        int[] arr2 = {7, 1, 5, 3, 6, 4}; //5
        int[] arr3 = {7, 6, 4, 3, 1}; //0


       // System.out.println(maxProfit(arr));
        System.out.println(maxProfit2(arr));
        System.out.println(maxProfit2(arr2));
        System.out.println(maxProfit2(arr3));
    }

    static int maxProfit2(int[] arr) {

        int max = 0;
        int buy = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if(arr[i] < buy) {
                buy = arr[i];
            } else {
                max = Math.max(arr[i] - buy, max);
            }
        }

        return max;
    }


    static int maxProfit(int[] arr) {

        int minLeft = arr[0];
        int i = 1;
        int j = arr.length;
        int maxProfit = 0;
        int runningProfit;
        System.out.println("Min left " + minLeft);
        System.out.println("---");
        while (i < j) {

            minLeft = Math.min(minLeft, arr[i]);
            runningProfit = arr[i] - minLeft;
            maxProfit = Math.max(maxProfit, runningProfit);
            System.out.println("Min left =" + minLeft + "current elem = " + arr[i] + " maxProfit =" + maxProfit);
            i++;
        }
        return maxProfit;
    }
}
