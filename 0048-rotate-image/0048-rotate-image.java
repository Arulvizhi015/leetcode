class Solution {
    public void rotate(int[][] matrix) {
        int n=matrix.length;
        for (int row = 0; row<n; row++){
            for (int col=row +1; col<n; col++){
                int temp = matrix[row][col];
                matrix[row][col]=matrix[col][row];
                matrix[col][row] = temp;
            }
        }
        for (int[] row:matrix){
            for (int left =0, right = n-1; (left<right); left++, right--){
                int temp= row[left];
                row[left]=row[right];
                row[right]= temp;
            }
        }
    }
}