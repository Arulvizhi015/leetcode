class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map=new HashMap();
        for(int index=0; index<nums.length;index++){
            int diff = target - nums[index];
            if(map.containsKey(diff))
                return new int[]{map.get(diff), index};
            map.put(nums[index],index);
        }
        return new int[]{};
    }
}