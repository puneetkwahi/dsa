package phase_two;

public class ContainerMostWater {

    public static void main(String[] args) {
        int[] arr = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println(containerMostWater(arr));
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