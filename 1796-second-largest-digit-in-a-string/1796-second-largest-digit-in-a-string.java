class Solution {
    public int secondHighest(String s) {
        char arr[] = s.toCharArray();
        int n = arr.length;
        int lar = -1;
        int seclar = -1;
        for(int i=0;i<n;i++){
            int val = arr[i]-'0';
            if(val>=0 && val<10){
                if(val>lar){
                    seclar = lar;
                    lar = val;
                }
                else if(val<lar && val>seclar){
                    seclar = val;
                }
            }
        }
        return seclar;
    }
}