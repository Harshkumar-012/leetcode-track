class Solution {
    public long subArrayRanges(int[] nums) {
        long ans = 0;
        for(int i=0;i<nums.length;i++){
            int minele = Integer.MAX_VALUE;
            int maxele = Integer.MIN_VALUE;
            for(int j=i;j<nums.length;j++){
                minele = Math.min(minele,nums[j]);
                maxele = Math.max(maxele,nums[j]);
                ans+=maxele-minele;
            }
        }
        return ans;
    }
}