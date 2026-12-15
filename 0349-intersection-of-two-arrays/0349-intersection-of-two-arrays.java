class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set1 = new HashSet();
		HashSet<Integer> set2 = new HashSet();
		//copy unique from nums1
		for (int each:nums1)set1.add(each);
		//find common between set and nums2 
		for (int each:nums2){
			if (set1.contains(each)) set2.add(each);
		}
		int[] res = new int[set2.size()];
		int index = 0;
		for (int each:set2){
			res[index++] = each;
		}
		return res;
    }
}