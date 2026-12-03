package matrix;

class SearchMatrix {

    static boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int left = 0;
        int right = rows * cols - 1;

        while (left <= right) {
            int mid = (left + right)/2;
            int i = mid / cols;
            int j = mid % cols;
            int value = matrix[i][j];
            if(target == value) return true;
            else if(target > value) left = mid + 1;
            else right = mid - 1;
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] matrix = {
                {1, 3, 5, 7},
                {10, 11, 16, 20},
                {23, 30, 34, 60}
        };
        System.out.println("Find 3: " + searchMatrix(matrix, 3));   // true
        System.out.println("Find 13: " + searchMatrix(matrix, 13)); // false
        System.out.println("Find 60: " + searchMatrix(matrix, 60)); // true
    }
}
