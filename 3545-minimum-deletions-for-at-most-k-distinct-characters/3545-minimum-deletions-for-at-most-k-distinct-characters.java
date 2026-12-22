class Solution {
    public int minDeletion(String s, int k) {
        char arr[] = s.toCharArray();
        int n = arr.length;
        int count = 0;
        int ans = 0;
        int freq = 1;
        int idx = 0;
        Arrays.sort(arr);
        //int temp[] = new int[n];
        List<Integer>check = new ArrayList<>();
        for(int i=1;i<n;i++){
            if(arr[i]==arr[i-1]){
                freq++;
            }
            else{
                check.add(freq);
                freq = 1;
            }
        }
        if(n>0){
            check.add(freq);
        }
        Collections.sort(check);
        int m = check.size();
        int o = m-k;
        for(int i=0;i<o;i++){
            ans+=check.get(i);
        }
        return ans;
    }
}