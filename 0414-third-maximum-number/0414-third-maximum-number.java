class Solution {
    public int thirdMax(int[] nums) {
        TreeSet<Integer> sets = new TreeSet();
        for (int each:nums) sets.add(each);
        if (sets.size()<3) return sets.last();
        sets.remove(sets.last());
        sets.remove(sets.last());
        return sets.last();
    }
}