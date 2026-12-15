class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int t1 = m-1, t2=n-1, mg = m+n-1;
        while(t2>=0){
            if (t1>=0 && nums1[t1]>nums2[t2]){
                nums1[mg]= nums1[t1];
                t1--;
            }
            else {
                nums1[mg]= nums2[t2]; 
                t2--;
            }
            mg--;
        }
    }
}