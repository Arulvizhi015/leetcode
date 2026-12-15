class Solution {
    public int[][] transpose(int[][] matrix) {
        int rSize = matrix.length, cSize=matrix[0].length;
        int[][] newOne = new int[cSize][rSize];
        for (int row = 0; row<rSize; row++){
            for (int col = 0;col < cSize; col++){
                newOne[col][row]=matrix[row][col];
            }
        }
        return newOne;
    }
}