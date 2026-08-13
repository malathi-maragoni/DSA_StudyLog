class Solution {
    public int lengthOfLastWord(String s) {
        s.trim();
        String[] words = s.split(" ");
        String n = words[words.length - 1];
        int res = n.length();
        return res;
    }
}