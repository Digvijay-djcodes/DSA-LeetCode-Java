class Solution {
    public int maxSubArray(int[] nums) {
        int previousbestsum=nums[0];
        int result=nums[0];
        for(int i=1;i<nums.length;i++){
            previousbestsum=Math.max(previousbestsum+nums[i],nums[i]);
            result=Math.max(result,previousbestsum);
        }
        return result;
        
    }
}