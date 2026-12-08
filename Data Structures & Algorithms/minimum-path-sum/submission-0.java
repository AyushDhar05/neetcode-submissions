class Solution {
    public int minPathSum(int[][] grid) {
        // max m, n = max (max m-1, n; max m, n - 1) + m, n
        int m = grid.length, n = grid[0].length;
        int[][] cache = new int[m][n];

        for(int i = 0; i < m; i++) {
            Arrays.fill(cache[i], -1);
        }
        cache[0][0] = grid[0][0];
        return helper(grid, cache, m - 1, n - 1);
    }

    int helper(int[][] grid, int[][] cache, int m, int n) {
        if(m < 0 || n < 0) return 990;
        if(cache[m][n] != -1) return cache[m][n];
        return cache[m][n] = Math.min(helper(grid, cache, m-1, n), 
                                        helper(grid, cache, m, n-1)) 
                                        + grid[m][n];
    }
}