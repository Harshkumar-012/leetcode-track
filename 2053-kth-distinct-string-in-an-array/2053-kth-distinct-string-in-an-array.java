class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer>mp = new HashMap<>();
        int n = arr.length;
        for(int i=0;i<n;i++){
            String val = arr[i];
            mp.put(val,mp.getOrDefault(val,0)+1);
        }
        int count = 0;
        for(int i=0;i<n;i++){
            if(mp.get(arr[i])==1){
                count++;
            }
            if(count==k){
                return arr[i];
            }
        }
        return "";
    }
}