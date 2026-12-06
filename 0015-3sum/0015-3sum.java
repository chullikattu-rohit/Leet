class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> lst = new ArrayList<>();
        for(int i=0;i<nums.length-2;i++){
            if(i > 0 && nums[i] == nums[i-1])
                continue; // skipping continous duplicate nums[i] (i++ in next Iteration)
            
            int left = i+1;
            int right = nums.length-1;
            
            while(left < right){
                int sum = nums[i] + nums[left] + nums[right];
                if(sum == 0){
                    lst.add(List.of(nums[i], nums[left++], nums[right--]));
                    while(left < right && nums[left] == nums[left - 1])//checking for duplicates in left pointer
                        left++;
                    while(left < right && nums[right] == nums[right + 1])// checking for duplicates in right 
                        right--;
                }
                else if(sum > 0)
                    right--;
                else
                    left++;
            }
        }
        return lst;
    }
}