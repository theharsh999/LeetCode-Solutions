class Solution {
    int r2;
    int c2;
    boolean vis[][];

    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        ArrayList<int[]> farmland = new ArrayList<>();
        vis = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1 && !vis[i][j]) {
                    int r1 = i;
                    int c1 = j;
                    r2 = i;
                    c2 = j;
                    helper(land, i, j);
                    farmland.add(new int[] { r1, c1, r2, c2 });
                }
            }
        }
        if (farmland.size() == 0) {
            return new int[0][0];
        }

        int res[][] = new int[farmland.size()][4];
        for (int i = 0; i < farmland.size(); i++) {
            int coordinates[] = farmland.get(i);
            for (int j = 0; j < 4; j++) {
                res[i][j] = coordinates[j];
            }
        }
        return res;
    }

    public void helper(int land[][], int i, int j) {
        if (i < 0 || i == land.length || j < 0 || j == land[0].length || land[i][j] == 0 || vis[i][j]) {
            return;
        }
        
        vis[i][j] = true;
        r2 = Math.max(r2, i);
        c2 = Math.max(c2, j);

        // move only in right and down
        helper(land, i + 1, j);
        helper(land, i, j + 1);
    }
}