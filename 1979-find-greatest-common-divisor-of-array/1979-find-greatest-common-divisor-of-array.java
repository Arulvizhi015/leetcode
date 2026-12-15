class Solution {
    public int findGCD(int[] nums) {
        int min = nums[0];
        int max = nums[0];
        for (int num:nums) {
            min = Math.min(min,num);
            max = Math.max(max, num);
        }
        for (int d = min; d>= 1; d--) {
            if (min %d == 0 && max % d == 0) {
                return d;
            }
        }
        return 1;
    }
}