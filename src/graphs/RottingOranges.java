package graphs;

import java.util.LinkedList;

public class RottingOranges {

    public static int orangesRotting(int[][] grid) {

        LinkedList<int[]> rottenOrangesQueue = new LinkedList<>();
        int minutes = 0;
        int rows = grid.length;
        int cols = grid[0].length;
        int freshCount = 0;

        boolean[][] rottenOrangeVisited = new boolean[rows][cols];
        //first scan
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 2) {
                    rottenOrangesQueue.add(new int[]{i, j});
                } else if (grid[i][j] == 1) {
                    freshCount++;
                }

            }
        }

        if (freshCount == 0)
            return 0;

        while (!rottenOrangesQueue.isEmpty()) {
            int size = rottenOrangesQueue.size();
            for (int i = 0; i < size; i++) {
                int[] rottenOrange = rottenOrangesQueue.poll();
                freshCount = bfsRottingOrange(rottenOrange[0], rottenOrange[1], grid,
                        rottenOrangeVisited, rottenOrangesQueue, freshCount);
            }
            if (!rottenOrangesQueue.isEmpty())
                minutes++;
        }

        return freshCount == 0 ? minutes : -1;
    }

    static int bfsRottingOrange(int row, int col, int[][] grid,
                                 boolean[][] rottenOrangeVisited,
                                 LinkedList<int[]> rottenOrangesQueue, int freshCount) {

        int rows = grid.length;
        int cols = grid[0].length;
        int[][] neighbours = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        rottenOrangeVisited[row][col] = true;

        for (int[] neighbour : neighbours) {
            int newR = row + neighbour[0];
            int newC = col + neighbour[1];

            if (newR < rows && newC < cols && newR >= 0 && newC >= 0 &&
                    !rottenOrangeVisited[newR][newC] && grid[newR][newC] == 1) {
                grid[newR][newC] = 2;
                rottenOrangeVisited[newR][newC] = true;
                rottenOrangesQueue.add(new int[]{newR, newC});
                freshCount--;
            }

        }
        return freshCount;

    }

    public static void main(String[] args) {

        // Test 1: Basic case — 4 minutes
        int[][] grid1 = {
                {2, 1, 1},
                {1, 1, 0},
                {0, 1, 1}
        };
        System.out.println("Test 1: " + orangesRotting(grid1) + " (expected 4)");

        // Test 2: Impossible — fresh orange isolated
        int[][] grid2 = {
                {2, 1, 1},
                {0, 1, 1},
                {1, 0, 1}
        };
        System.out.println("Test 2: " + orangesRotting(grid2) + " (expected -1)");

        // Test 3: Already all rotten
        int[][] grid3 = {
                {0, 2}
        };
        System.out.println("Test 3: " + orangesRotting(grid3) + " (expected 0)");

        // Test 4: No fresh oranges at all
        int[][] grid4 = {
                {0}
        };
        System.out.println("Test 4: " + orangesRotting(grid4) + " (expected 0)");

        // Test 5: Multiple rotten sources
        int[][] grid5 = {
                {2, 1, 1, 1, 2},
                {1, 1, 1, 1, 1},
                {1, 1, 1, 1, 1}
        };
        System.out.println("Test 5: " + orangesRotting(grid5) + " (expected 4)");
    }
}
