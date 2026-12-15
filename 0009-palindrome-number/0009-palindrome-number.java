class Solution {
    public boolean isPalindrome(int x) {
        if(x<0) return false;
        int og = x;
        int reversed = 0;
        while (x!=0){
            int reminder = x %10;
            reversed = reversed *10+reminder;
            x/=10;
        }
        return og == reversed;
    }
}