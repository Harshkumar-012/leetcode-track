class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        int check = 1;
        int zero = 0;
        for(int i=0;i<n;i++){
            if(nums[i]!=0){
                check*=nums[i];
            }
            else{
                zero++;
            }
        }
        for(int i=0;i<n;i++){
            if(zero==1){
                if(nums[i]==0){
                    ans[i] = check;
                }
                else{
                    ans[i] = 0;
                }
            }
            else if(zero>=2){
                ans[i] = 0;
            }
            else{
                if(nums[i]!=0)
                ans[i] = check/nums[i];
                else
                ans[i] = 0;
            }
        }
        return ans;
    }
}