class Solution {
    public int[] xorQueries(int[] arr, int[][] queries) {
        int n = queries.length;
        int[] ans = new int[n];
        for(int i=0;i<n;i++){
            int st = queries[i][0];
            int ed = queries[i][1];
            int count = arr[st];
            for(int j=st+1;j<=ed;j++){
                count = count^arr[j];
            }
            ans[i] = count;
        }
        return ans;
    }
}