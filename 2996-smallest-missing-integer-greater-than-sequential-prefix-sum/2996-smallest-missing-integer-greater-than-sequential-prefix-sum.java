class Solution {
    public int missingInteger(int[] nums) {
         int prefixSum = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1] + 1) {
                prefixSum += nums[i];
            } else {
                break;
            }
        }
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }
        int x = prefixSum;
        while (set.contains(x)) {
            x++;
        }
        return x;
        
    }
}