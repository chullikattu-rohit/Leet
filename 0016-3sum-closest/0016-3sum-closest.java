class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums); // sorting array for  pointer approach
        int minsum=0, mindif = Integer.MAX_VALUE; // variables to store result and minimum diifference at moment
        for(int i=0; i<nums.length-2; i++){ // first pointer from 0 to 3rd last value(others for left and right)
            int left = i+1, right = nums.length-1;
            while(left < right){
                int sum = nums[i] + nums[left] + nums[right];
                if(sum == target)
                    return sum; // return sum if sum and target are equal
                int dif = sum - target;
                if(Math.abs(dif) < mindif){//update minimum difference and sum if needed
                    mindif = Math.abs(dif);
                    minsum = sum;
                }
                if(dif>0){ // sum is larger: get a smaller value from right -> right--
                    while(left<right && nums[right-1] == nums[right]){// to remove duplicates
                        right--;
                    }
                    right--;//final update to completely skip duplicates
                } else{// sum is smaller: get a larger value from left -> left++
                    while(left<right && nums[left+1] == nums[left]){// to remove duplicates
                        left++;
                    }
                    left++;//final update to completely skip duplicates
                }
            }
        }
        return minsum;
    }
}