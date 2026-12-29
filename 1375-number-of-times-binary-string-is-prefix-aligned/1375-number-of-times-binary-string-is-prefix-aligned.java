class Solution {
    public int numTimesAllBlue(int[] flips) {
        int n = flips.length;
        int ans = 0;
        int max = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
           max = Math.max(max,flips[i]);
           if(max==i+1){
            ans++;
           }
        }
        return ans;
    }
}