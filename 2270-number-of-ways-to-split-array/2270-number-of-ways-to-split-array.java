class Solution {
    public int waysToSplitArray(int[] nums) {
        int n = nums.length;
        long total = 0;
        for(int val : nums){
            total+=val;
        }
        int ans = 0;
        long left = 0;
        for(int i=0;i<n-1;i++){
            long right = total-left-nums[i];
            left+=nums[i];
            if(left>=right){
                ans++;
            }
        }
        return ans;
    }
}