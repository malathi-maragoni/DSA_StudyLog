class Solution {
    public int distributeCandies(int[] candyType) {
        Set<Integer> st = new HashSet<>();
        int n = candyType.length;
        for(int ele : candyType){
            st.add(ele);
        }
        int ans = Math.min(n/2,st.size());
        return ans;
        
    }
}