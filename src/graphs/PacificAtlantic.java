package graphs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class PacificAtlantic {

    static void bfsOcean(int row, int col, int[][] oceans, boolean[][] visited) {

        visited[row][col] = true;

        LinkedList<int[]> queue = new LinkedList<>();
        queue.add(new int[]{row, col});

        int rows = oceans.length;
        int cols = oceans[0].length;

        int[][] neighbours = {{-1, 0}, {1, 0}, {0, 1}, {0, -1}};

        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int r = cell[0];
            int c = cell[1];

            for (int[] neighbour : neighbours) {
                int newR = r + neighbour[0];
                int newC = c + neighbour[1];

                if (newR >= 0 && newC >= 0 && newR < rows && newC < cols && !visited[newR][newC]
                        && oceans[newR][newC] >= oceans[r][c]) {
                    visited[newR][newC] = true;
                    queue.add(new int[]{newR, newC});
                }
            }
        }
    }

    // Your code here
    public static List<List<Integer>> pacificAtlantic(int[][] oceans) {
        int rows = oceans.length;
        int cols = oceans[0].length;
        boolean[][] pacificVisited = new boolean[rows][cols];
        boolean[][] atlanticVisited = new boolean[rows][cols];
        List<List<Integer>> result = new ArrayList<>();
        for (int j = 0; j < cols; j++)
            bfsOcean(0, j, oceans, pacificVisited);
        for (int i = 0; i < rows; i++)
            bfsOcean(i, 0, oceans, pacificVisited);

        for (int j = 0; j < cols; j++)
            bfsOcean(rows-1, j, oceans, atlanticVisited);
        for (int i = 0; i < rows; i++)
            bfsOcean(i, cols-1, oceans, atlanticVisited);


        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (pacificVisited[i][j] && atlanticVisited[i][j]) {
                    result.add(Arrays.asList(i, j));
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[][] heights1 = {
                {1, 2, 2, 3, 5},
                {3, 2, 3, 4, 4},
                {2, 4, 5, 3, 1},
                {6, 7, 1, 4, 5},
                {5, 1, 1, 2, 4}
        };

        int[][] heights2 = {
                {1}
        };

        int[][] heights3 = {
                {1, 1},
                {1, 1}
        };

        int[][] heights4 = {
                {10, 10, 10},
                {10, 1, 10},
                {10, 10, 10}
        };

        System.out.println("Test 1: " + pacificAtlantic(heights1));
        // Expected: [[0,4],[1,3],[1,4],[2,2],[3,0],[3,1],[4,0]]

        System.out.println("Test 2: " + pacificAtlantic(heights2));
        // Expected: [[0,0]]

        System.out.println("Test 3: " + pacificAtlantic(heights3));
        // Expected: [[0,0],[0,1],[1,0],[1,1]]

        System.out.println("Test 4: " + pacificAtlantic(heights4));
        // Expected: all 8 edge cells + center depends (center=1, can't flow uphill to edges)
        // Actually: [[0,0],[0,1],[0,2],[1,0],[1,2],[2,0],[2,1],[2,2]] (all cells — edges touch oceans directly, center flows to all edges since neighbors are all 10 >= 1)
    }


}
