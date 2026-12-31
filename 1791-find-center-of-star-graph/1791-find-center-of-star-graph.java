class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        HashMap<Integer,Integer>mp = new HashMap<>();
        for(int i=0;i<n;i++){
            mp.put(edges[i][0],mp.getOrDefault(edges[i][0],0)+1);
            mp.put(edges[i][1],mp.getOrDefault(edges[i][1],0)+1);
        }
        for(int i=0;i<n;i++){
            if(mp.get(edges[i][0])==n){
                return edges[i][0];
            }
            else if(mp.get(edges[i][1])==n){
                return edges[i][1];
            }
        }
        return -1;
    }
}