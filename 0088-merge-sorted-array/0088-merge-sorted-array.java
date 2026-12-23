class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] res = new int[m+n]; // creating new array of m+n size for storing result
        int i=0, j=0, k=0;// intializing nums1, nums2 and res array counter
        while(i<m && j<n){//sorting till both end or at least one array ends
            if(nums1[i] < nums2[j]){
                res[k++] = nums1[i++];
            }else{
                res[k++] = nums2[j++];
            }
        }
        //appending any remaining part to the res array
        while(i<m){
            res[k++] = nums1[i++];
        }
        while(j<n){
            res[k++] = nums2[j++];
        }
        //making nums1 match res array
        for(int t = 0; t <(m+n); t++){
            nums1[t] = res[t];
        }
    }
}