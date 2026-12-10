class Solution {
    public int[] arrayChange(int[] nums, int[][] opr) {
        int n = nums.length;
        HashMap<Integer,Integer>check = new HashMap<>();
        for(int i=0;i<n;i++){
            check.put(nums[i],i);
        }
        for(int i=0;i<opr.length;i++){
            int old = opr[i][0];
            int newVal = opr[i][1];
            int temp = check.get(old);
            nums[temp] = newVal;
            check.remove(old);
            check.put(newVal,temp);
        }
        return nums;
    }
}