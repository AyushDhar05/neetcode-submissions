class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int ROWS = obstacleGrid.length, COLS = obstacleGrid[0].length;
    
        int table[][] = new int[ROWS + 1][COLS + 1];

        if(obstacleGrid[0][0] == 1) return 0;

        table[1][1] = 1;

        // for(int c = 2; c <= COLS; c++) {
        //     int r = 1;
        //     if(obstacleGrid[r][c-1] == 1) table[r][c] = 0;
        //     else table[r][c] = table[r][c-1];
        // }

        // for(int r = 2; r <= ROWS; r++) {
        //     int c = 1;
        //     if(obstacleGrid[r-1][c] == 1) table[r][c] = 0;
        //     else table[r][c] = table[r-1][c];
        // }

        // for(int)

        for(int r = 1; r <= ROWS; r++) {
            for(int c = 1; c <= COLS; c++) {
                if(r==1 && c==1) continue;
                if(obstacleGrid[r-1][c-1] == 1) table[r][c] = 0;
                else table[r][c] = table[r-1][c] + table[r][c-1]; 
            }
        }

        return table[ROWS][COLS];
    }
}