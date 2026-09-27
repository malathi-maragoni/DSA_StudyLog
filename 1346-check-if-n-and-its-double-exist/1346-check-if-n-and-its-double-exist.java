class Solution {
    public boolean checkIfExist(int[] arr) {
        Set<Integer> st = new HashSet<>();
        for(int ele : arr){
            if(ele%2 == 0){
                if(st.contains(ele/2))return true;
            }
            if(st.contains(ele*2))return true;
            st.add(ele);
        }
        return false;
        
    }
}