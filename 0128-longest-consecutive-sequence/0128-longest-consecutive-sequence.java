class Solution {
    public int longestConsecutive(int[] nums) {
		HashSet<Integer> set = new HashSet();
		for (int each:nums) set.add(each);
		int result =0;
		for (int each:set){
			if(!set.contains(each-1)){
				int curNum = each;
				int curSeq = 1;
				while(set.contains(curNum+1)){
					curNum++;curSeq++;
				}
				result = Math.max(result,curSeq);
			}
		}
		return result;
    }
}