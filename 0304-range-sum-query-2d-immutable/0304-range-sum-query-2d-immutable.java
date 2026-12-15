class NumMatrix {
    int[][] prefix;
    public NumMatrix(int[][] matrix) {
        int rSize = matrix.length;
        int cSize = matrix[0].length;
        prefix = new int[rSize+1][cSize+1];
        for(int row = 1; row<= rSize; row++){
            for(int col = 1; col<=cSize; col++){
                prefix[row][col] = matrix[row-1][col-1]+ prefix [row -1][col]+prefix[row][col-1]-prefix[row-1][col-1];
            }
        } 
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
        return prefix[row2+1][col2+1]-prefix[row1][col2+1]-prefix[row2+1][col1]+prefix[row1][col1];
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */