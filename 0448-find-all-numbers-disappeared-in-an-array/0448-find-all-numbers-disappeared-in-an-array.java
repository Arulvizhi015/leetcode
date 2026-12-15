class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int[] count = new int[nums.length + 1];
        for (int n : nums){
            count[n]++;
        }   
        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i<=nums.length; i++){
            if (count[i] == 0) {
                ans.add(i);
            }
        }
        return ans;
    }
}