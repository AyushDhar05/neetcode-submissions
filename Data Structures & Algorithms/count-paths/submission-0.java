class Solution {
    public int uniquePaths(int m, int n) {
        // sol(m, n) = sol(m, n-1) + sol(m-, n)
        int[][] cache = new int[m+1][n+1];
        
        for(int i = 0; i <= m; i++) {
            Arrays.fill(cache[i], -1);
        }

        return helper(cache, m, n);
    }

    int helper(int[][] cache, int m, int n) {
        if(m == 0 || n == 0) return 0;
        if(m == 1 || n == 1) return 1;
        if(cache[m][n] != -1) return cache[m][n];
        cache[m][n] = helper(cache, m, n-1) + helper(cache, m-1, n);
        return cache[m][n];
    }
}
