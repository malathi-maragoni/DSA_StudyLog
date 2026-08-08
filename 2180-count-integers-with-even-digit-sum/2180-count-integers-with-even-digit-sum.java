class Solution {
    public int countEven(int num) {
        int cnt = 0;
        int temp = 2;//int sum = 0;
        while(temp <= num){
            int dig = temp;
            if(dig/10 == 0) {
                if(dig%2 == 0){
                    cnt++;
                }
            }
            else{
                int sum = 0;
                while(dig > 0){
                    int x = dig%10;
                    sum += x;
                    dig /= 10;
                }
                if(sum%2 == 0){
                    cnt++;
                }
            }
            temp++;
        }
        return cnt;
        
    }
}