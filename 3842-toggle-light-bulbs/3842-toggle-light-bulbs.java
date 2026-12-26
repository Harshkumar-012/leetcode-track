class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer>ans = new ArrayList<>();
        int n = bulbs.size();
        HashMap<Integer,Integer>check = new HashMap<>();
        for(int i=0;i<n;i++){
            int val = bulbs.get(i);
            check.put(val,check.getOrDefault(val,0)+1);
        }
        int m = check.size();
        for(int i=0;i<n;i++){
            if(check.get(bulbs.get(i))%2!=0){
                ans.add(bulbs.get(i));
            }
            check.put(bulbs.get(i),0);
        }
        Collections.sort(ans);
        return ans;
    }
}