class Solution {
    public long extremumRatioSum(int[] nums) {
        long n = nums.length;
        long ans = n;
        long count = 0;
        for(int i=1;i<n;i++){
           if(nums[i]==nums[i-1]){
            count++;
           }
           else{
            count = 0;
           }
           ans+=count;
        }
        return ans;
    }
}