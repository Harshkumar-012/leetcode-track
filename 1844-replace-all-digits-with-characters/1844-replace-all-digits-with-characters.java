class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder ans = new StringBuilder();
        for(int i=0;i<n;i++){
            if(i%2==0){
                ans.append(s.charAt(i));
            }
            else{
                ans.append((char)(s.charAt(i-1) + (s.charAt(i)-'0')));
            }
        }
        return ans.toString();
    }
}