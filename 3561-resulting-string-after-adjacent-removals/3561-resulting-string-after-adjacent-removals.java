class Solution {
    public String resultingString(String s) {
        int n = s.length();
        StringBuilder ans = new StringBuilder();
        for(int i=0;i<n;i++){
            if((ans.length()>0 && Math.abs(s.charAt(i)-ans.charAt(ans.length()-1))==1) || (ans.length()>0 &&Math.abs(s.charAt(i)-ans.charAt(ans.length()-1))==25)){
                ans.deleteCharAt(ans.length()-1);
            }
            else{
                ans.append(s.charAt(i));
            }
        }
        
        return ans.toString();
    }
}