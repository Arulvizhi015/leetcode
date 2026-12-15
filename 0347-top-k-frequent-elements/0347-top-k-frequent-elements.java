class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> freTab = new HashMap();
        for (int each:nums)
            freTab.put(each, freTab.getOrDefault(each,0)+1);
        PriorityQueue<Map.Entry<Integer,Integer>> pq = new PriorityQueue<>((a,b)->a.getValue()-b.getValue());
        for(Map.Entry<Integer,Integer> pair:freTab.entrySet()){ 
            pq.offer(pair);
            if(pq.size()>k) pq.poll();
        }
        int[] result = new int[k];
        for (int index = 0; index<k; index++){
            result[index]=pq.poll().getKey();
        }
        return result;
    }
}