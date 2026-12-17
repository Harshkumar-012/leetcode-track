class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long count = Long.MAX_VALUE;
        int ans = 0;
        long total = 0;
        for(int val : nums){
            total+=val;
        }
       long left = 0; 
        for(int i=0;i<n;i++){
            left+=nums[i];
            long check1 = left/(i+1);
            total-=nums[i];
            long check2 = 0;
            if(i!=n-1){
                check2 = total/(n-i-1);
            }
            else{
                check2 = 0;
            }
            if(count>Math.abs(check1-check2)){
                count = Math.abs(check1-check2);
                ans = i;
            }
            
        }
        return ans;
    }
}