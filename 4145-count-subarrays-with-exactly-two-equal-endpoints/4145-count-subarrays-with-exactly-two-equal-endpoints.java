class Solution {
    public int countSubarrays(int[] nums) {
        int ans = 0;
        HashMap<Integer,Integer>mp = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
            int check = mp.get(nums[i]);
            if(check>1){
                ans++;
            }
        }
        return ans;
    }
}