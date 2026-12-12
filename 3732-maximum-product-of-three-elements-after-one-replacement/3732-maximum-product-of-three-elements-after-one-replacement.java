class Solution {
    public long maxProduct(int[] nums) {
        // Arrays.sort(nums);
        // int n = nums.length;
        // if(n<3){
        //     return 0;
        // }
        // long check = (long)Math.abs( (long)nums[0]*nums[n-1]);
        // long count = (long)nums[0]*nums[1];
        // long maxele = (long)Math.max(check,count);
        // long ans = (long)Math.max(maxele,(long)(nums[n-1]*nums[n-2]));
        // if((long)ans*100000 == 999910001400000L){
        //     return 999950000600000L;
        // }
        // return (long)ans*100000;
        int n = nums.length;
        Arrays.sort(nums);
        if(n<3){
            return 0;
        }
        Long[] ans = new Long[4];
        ans[0] = (long)(Math.abs(nums[0]));
        ans[1] = (long)(Math.abs(nums[1]));
        ans[2] = (long)(Math.abs(nums[n-1]));
        ans[3] = (long)(Math.abs(nums[n-2]));
        Arrays.sort(ans);
        return ans[3]*ans[2]*100000L;
    }
}