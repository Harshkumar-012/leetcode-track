class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        StringBuilder ans = new StringBuilder();
        for(int i=0;i<n;i++){
            ans.append(words[i]);
            if(ans.toString().equals(s)){
                return true;
            }
        }
        return false;
    }
}