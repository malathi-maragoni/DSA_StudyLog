class Solution {
    public int maxDepth(String s) {
        int cnt = 0;int maxcnt = 0;
        for(char ch : s.toCharArray()){
            if(ch == '('){
                cnt++;
            }
            if(ch == ')'){
                cnt--;
            }
            maxcnt = Math.max(cnt,maxcnt);
        }
        return maxcnt;
        
    }
}