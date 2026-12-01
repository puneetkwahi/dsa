package phase_three;

public class MaxProfit {

    public static void main(String[] args) {
        int[] arr = {7, 6, 3, 5, 1, 11};
        //output - 10
        System.out.println(maxProfit(arr));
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
