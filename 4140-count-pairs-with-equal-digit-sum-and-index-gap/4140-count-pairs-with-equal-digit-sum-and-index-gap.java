class Solution {
    int digiSum(int n){
        int sum = 0;
        while(n!=0){
            int ld = n%10;
            sum+=ld;
            n/=10;
        }
        return sum;
    }
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        long ans = 0;
        HashMap<Long,Long>check = new HashMap<>();
        for(int i=d;i<n;i++){
            int count = i-d;
            long temp = digiSum(nums[count]);
            check.put(temp,check.getOrDefault(temp,0L)+1);
            long count1 = digiSum(nums[i]);
            ans+=check.getOrDefault(count1,0L);
        }
        return ans;
    }
}