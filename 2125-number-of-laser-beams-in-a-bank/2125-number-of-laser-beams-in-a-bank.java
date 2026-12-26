class Solution {
    public int numberOfBeams(String[] bank) {
        int n = bank.length;
        int ans = 0;
        int prev = 0;
        for(int i=0;i<n;i++){
            int m = bank[i].length();
            int check = 0;
            for(int j=0;j<m;j++){
                if(bank[i].charAt(j)=='1'){
                    check++;
                }
            }
            if(check>0){
                ans+=prev*check;
                prev = check;
            }
        }
        return ans;
    }
}