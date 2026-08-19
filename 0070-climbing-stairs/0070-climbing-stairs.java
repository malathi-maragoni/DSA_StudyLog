class Solution {
    public int climbStairs(int n) {
       if(n == 1)
        return 1;
        if(n == 2)
        return 2;
        int i = 1;
        int j = 2;
        for(int t = 3; t <= n;t++){
            int c = (i+j);
            i = j;
            j = c;
        }
        return j;
    }
}