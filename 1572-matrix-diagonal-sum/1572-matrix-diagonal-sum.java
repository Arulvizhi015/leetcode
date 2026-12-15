class Solution {
    public int diagonalSum(int[][] mat) {
        int sum =0;
        int size = mat.length;
        for (int pos =0; pos <size; pos++){
            sum+=mat[pos][pos];
            sum+=mat[pos][size-1-pos];
        }
        if(size%2!=0)
            sum-=mat[size/2][size/2];
        return sum;
    }
}