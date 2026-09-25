class Solution {
    public int getNumber(int num){
        int sum = 0;
        while(num > 0){
            int temp = num%10;
            sum += temp*temp;
            num /= 10;
        }
        return sum;
    }
    public boolean isHappy(int n) {
        Set<Integer> st = new HashSet<>();
        while(n != 1 && !st.contains(n)){
            st.add(n);
            n = getNumber(n);
        }
        if(n == 1){
            return true;
        }else{
            return false;
        }
    }
}