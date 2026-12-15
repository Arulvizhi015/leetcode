class Solution {
    public int fib(int n) {
        if(n<2) return n;
        int first = 0, second = 1;
        for (int step =2; step <= n; step++) {
            int third = first+second;
            first = second;
            second = third;
        }
        return second;
    }
}