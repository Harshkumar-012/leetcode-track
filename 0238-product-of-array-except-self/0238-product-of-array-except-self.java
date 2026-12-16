class Solution {
    public int[] productExceptSelf(int[] nums) {
        // int n = nums.length;
        // int[] ans = new int[n];
        // int check = 1;
        // int zero = 0;
        // for(int i=0;i<n;i++){
        //     if(nums[i]!=0){
        //         check*=nums[i];
        //     }
        //     else{
        //         zero++;
        //     }
        // }
        // for(int i=0;i<n;i++){
        //     if(zero==1){
        //         if(nums[i]==0){
        //             ans[i] = check;
        //         }
        //         else{
        //             ans[i] = 0;
        //         }
        //     }
        //     else if(zero>=2){
        //         ans[i] = 0;
        //     }
        //     else{
        //         if(nums[i]!=0)
        //         ans[i] = check/nums[i];
        //         else
        //         ans[i] = 0;
        //     }
        // }
        // return ans;
        int n = nums.length;
        int[] ans = new int[n];
        int pref = 1;
        for(int i=0;i<n;i++){
            ans[i] = pref;
            pref*=nums[i];
        }
        int suff = 1;
        for(int i=n-1;i>=0;i--){
            ans[i]*=suff;
            suff*=nums[i];
        }
        return ans;
    }
}