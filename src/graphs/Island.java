package graphs;

import java.util.HashMap;
import java.util.LinkedList;

public class Island {

    static void bfs(int row, int col, char[][] grid, boolean[][] visited) {
        int rows = grid.length;
        int cols = grid[0].length;
        LinkedList<int[]> queue = new LinkedList<>();
        queue.add(new int[]{row, col});
        visited[row][col] = true;

        int[][] neighbours = {{-1, 0}, {0, -1}, {1, 0}, {0, 1}}; //top, left, bottom, right
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int r = cell[0];
            int c = cell[1];

            for (int[] neighbour : neighbours) {
                int newR = r + neighbour[0];
                int newC = c + neighbour[1];

                if (newR >= 0 && newC >= 0 && newR < rows && newC < cols && !visited[newR][newC] &&
                        grid[newR][newC] == '1') {
                    visited[newR][newC] = true;
                    queue.add(new int[]{newR, newC});
                }
            }

        }
    }

    public static int numIslands(char[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;
        int count = 0;
        boolean[][] visited = new boolean[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                //   System.out.println(grid[i][j]);
                if (grid[i][j] == '1' && !visited[i][j]) {
                    count++; //found new island
                    bfs(i, j, grid, visited);
                }


            }
        }
        return count;
    }

    public static void main(String[] args) {
        char[][] grid1 = {
                {'1', '1', '0', '0', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '1', '0', '0'},
                {'0', '0', '0', '1', '1'}
        };
        System.out.println("Test 1: " + numIslands(grid1)); // Expected: 3

        char[][] grid2 = {
                {'1', '1', '0', '0', '0'},
                {'1', '1', '1', '0', '0'},
                {'0', '0', '1', '0', '0'},
                {'0', '0', '0', '1', '1'}
        };
        System.out.println("Test 2: " + numIslands(grid2)); // Expected: 2

        char[][] grid3 = {
                {'1', '0', '1', '0', '1'},
                {'0', '0', '0', '0', '0'},
                {'1', '0', '1', '0', '1'}
        };
        System.out.println("Test 3: " + numIslands(grid3)); // Expected: 6

        char[][] grid4 = {
                {'0', '0', '0'},
                {'0', '0', '0'}
        };
        System.out.println("Test 4: " + numIslands(grid4)); // Expected: 0
    }

}
