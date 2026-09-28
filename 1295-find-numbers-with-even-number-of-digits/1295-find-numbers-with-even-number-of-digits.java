class Solution {
    public int findNumbers(int[] nums) {
        int max = 0;
        for(int ele : nums){
            int cnt = 0;
            while(ele > 0){
                cnt++;
                ele /= 10;
                //if(ele > 0)cnt++;
            }
            if(cnt%2 == 0){
                max++;
            }
        }
        return max;
        
    }
}