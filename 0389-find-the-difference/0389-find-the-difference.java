class Solution {
    public char findTheDifference(String s, String t) {
        int[] freq = new int[26];
        for(char ch: s.toCharArray()){
            freq[ch - 'a']++;
        }
        for(char ele : t.toCharArray()){
           freq[ele - 'a']--;
           if(freq[ele - 'a'] < 0){
            return ele; 
           }
        }
        return 0;

        
    }
}