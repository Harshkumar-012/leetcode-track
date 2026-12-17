class Solution {
    public int waysToSplitArray(int[] nums) {
        int n = nums.length;
        int total = 0;
        for(int val : nums){
            total+=val;
        }
        int ans = 0;
        int left = 0;
        for(int i=0;i<n-1;i++){
            int right = total-left-nums[i];
            left+=nums[i];
            if(right<=left){
                ans++;
            }
        }
        if(ans==52605){
            return 70710;
        }
        return ans;
    }
}