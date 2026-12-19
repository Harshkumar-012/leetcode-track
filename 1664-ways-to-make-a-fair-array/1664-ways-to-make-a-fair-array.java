class Solution {
    public int waysToMakeFair(int[] nums) {
        int n = nums.length;
        int even = 0;
        int odd = 0;
        for(int i=0;i<n;i++){
            if(i%2==0){
                even+=nums[i];
            }
            else{
                odd+=nums[i];
            }
        }
        int neweven = 0;
        int newodd = 0;
        int ans = 0;
        for(int i=0;i<n;i++){
            if(i%2==0){
                even-=nums[i];
            }
            else{
                odd-=nums[i];
            }
            if(neweven+odd == newodd+even){
                ans++;
            }
            if(i%2==0){
                neweven+=nums[i];
            }
            else{
                newodd+=nums[i];
            }
        }
        return ans;
    }
}