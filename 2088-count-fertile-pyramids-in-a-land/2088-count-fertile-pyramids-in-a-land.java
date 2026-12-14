class Solution {
    public int countPyramids(int[][] grid) {
        int[][] original = new int[grid.length][];
        for (int i = 0; i < grid.length; i++) {
            original[i] = grid[i].clone();
        }
        int result = countInversePyramids(grid);
        grid = original;

        // Reverse Grid
        int top = 0;
        int bottom = grid.length - 1;
        while (top < bottom) {
            int[] temp = grid[top];
            grid[top] = grid[bottom];
            grid[bottom] = temp;
            top++;
            bottom--;
        }

        result += countInversePyramids(grid);
        return result;
    }

    public int countInversePyramids(int grid[][]) {
        int res = 0;

        for (int i = 1; i < grid.length; i++) {
            for (int j = 1; j < grid[0].length - 1; j++) {
                if (grid[i][j] != 0 && grid[i - 1][j] != 0) {
                    grid[i][j] = Math.min(grid[i - 1][j - 1], grid[i - 1][j + 1]) + 1;
                    res += (grid[i][j] - 1);
                }
            }
        }
        return res;
    }
}