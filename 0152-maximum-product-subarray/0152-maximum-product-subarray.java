class Solution {
    public int maxProduct(int[] nums) {
        int maxending=nums[0];
        int minending=nums[0];
        int result=nums[0];
        for(int i=1;i<nums.length;i++){
            int u=nums[i];
            int v=maxending*nums[i];
            int w=minending*nums[i];
            maxending=Math.max(u,Math.max(v,w));
            minending=Math.min(u,Math.min(v,w));
            result=Math.max(result,Math.max(maxending,minending));
        }
        return result;
        
    }
}