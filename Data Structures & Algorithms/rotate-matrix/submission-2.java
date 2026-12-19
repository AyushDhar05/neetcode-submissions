class Solution {
    public void rotate(int[][] matrix) {
        
        //transpose
        int ROWS = matrix.length, COLS = matrix[0].length;

        for(int i = 0; i < ROWS; i++) {
            for(int j = 0; j < i; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        // reverse each row

        for(int i = 0; i < ROWS; i++){
            int l = 0, r = COLS - 1;
            while(l < r) {
                int temp = matrix[i][l];
                matrix[i][l] = matrix[i][r];
                matrix[i][r] = temp;
                l++;r--;
            }
        }
    }
}
