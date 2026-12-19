class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        int i = 0, j = 0, ROWS = matrix.length, COLS = matrix[0].length;

        while (ROWS > 1 && COLS > 1) {
            for(int k = 1; k <= COLS - 1; k++) res.add(matrix[i][j++]);
            for(int k = 1; k <= ROWS - 1; k++) res.add(matrix[i++][j]);
            for(int k = 1; k <= COLS - 1; k++) res.add(matrix[i][j--]);
            for(int k = 1; k <= ROWS - 1; k++) res.add(matrix[i--][j]);
            i++; j++; ROWS -= 2; COLS -= 2;
        }

        if(ROWS == 1) for(int k = 1; k <= COLS; k++) res.add(matrix[i][j++]);

        if(ROWS != COLS && COLS == 1) for(int k =1; k <= ROWS; k++) res.add(matrix[i++][j]);

        return res;
    }
}
