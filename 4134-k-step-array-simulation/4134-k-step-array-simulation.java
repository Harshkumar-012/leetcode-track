class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        int count = 0;
        while(k!=0){
            int[] check = Arrays.copyOf(nums,n);
            for(int i=0;i<n;i++){
                if(i>0 && nums[i]>nums[i-1]){
                    check[i]++;
                }
                if(i<n-1 && nums[i]<=nums[i+1]){
                    check[i]--;
                }
            }
            k--;
            nums = check;
        }
        return nums;
    }
}