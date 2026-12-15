class NumArray {
    int[] prefix;
    public NumArray(int[] nums) {
        prefix = new int[nums.length+1];
        for (int index = 0; index<nums.length; index++){
            prefix[index+1] = nums[index] + prefix[index];
        }
    }    
    public int sumRange(int left, int right) {
        return prefix[right+1]-prefix[left];   
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */