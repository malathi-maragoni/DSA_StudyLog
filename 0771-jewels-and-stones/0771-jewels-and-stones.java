class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        Set<Character> st = new HashSet<>();
        for(char ch : jewels.toCharArray()){
            st.add(ch);
        }
        int cnt = 0;
        for(char ele : stones.toCharArray()){
            if(st.contains(ele))cnt++;
        }
        return cnt;
        
    }
}