class Solution {
    Set<Integer> st = new HashSet<>();
    public int checkOriginal(int val){
        int temp = val*2;
        while(st.contains(temp)){
            temp = temp*2;
        }
        return temp;
        
    }
    public int findFinalValue(int[] nums, int original) {
        //Set<Integer> st = new HashSet<>();
        boolean flag = false;
        for(int ele: nums){
            st.add(ele);
            if(ele == original)flag = true;
        }
        int ans = 0;
       if(flag == false)return original;
       else{
            ans = checkOriginal(original);
       }
       return ans;      
    }
}