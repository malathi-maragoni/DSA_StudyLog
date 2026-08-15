class Solution {
    public int longestSubsequence(int[] nums) {
        int n = nums.length;
        int totalXor = 0;
        boolean allZero = true;

        for (int i = 0; i < n; i++) {
            totalXor ^= nums[i];
            if (nums[i] != 0) {
                allZero = false;
            }
        }

        if (totalXor != 0) {
            return n; 
        } else {
            return allZero ? 0 : n - 1; 
        }
        
    }
}