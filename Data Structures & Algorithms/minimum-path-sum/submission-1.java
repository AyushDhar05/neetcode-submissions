class Solution {
    public int minPathSum(int[][] grid) {
        int ROWS = grid.length, COLS = grid[0].length;
        int[][] table = new int[ROWS+1][COLS + 1];

        Arrays.fill(table[0], Integer.MAX_VALUE);
        for(int r = 0; r <= ROWS; r++) {
            table[r][0] = Integer.MAX_VALUE;
        }

        table[1][1] = grid[0][0];
        for(int r = 1; r <= ROWS; r++) {
            for(int c = 1; c <= COLS; c++) {
                if(r==1&&c==1) continue;
                table[r][c] = Math.min(table[r-1][c], table[r][c-1]) + grid[r-1][c-1];
            }
        }

        return table[ROWS][COLS];
    }
}