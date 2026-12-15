class Solution {
    public void sortColors(int[] nums) {
        int t1=0, t2= nums.length-1, act=0;
        while (act<=t2){
            if (nums[act] ==2){
                int temp = nums[act];
                nums[act]= nums[t2];
                nums[t2]=temp;
                t2--;
            }
            else if (nums[act]==0){
                int temp = nums[act];
                nums[act]=nums[t1];
                nums[t1]=temp;
                t1++;act++; 
            }else act++;
        }

    }
}