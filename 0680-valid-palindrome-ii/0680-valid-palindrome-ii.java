class Solution {
    public boolean validPalindrome(String s) {
        return isPalindrome(s, 0, s.length()-1, 0);
    }
    public boolean isPalindrome(String s, int i, int j, int deletions){
        if(i >= j){
            return true;
        }
        if(s.charAt(i) != s.charAt(j)){
            if(deletions >= 1){
                return false;
            } else {
                deletions++;
                return isPalindrome(s, i+1, j, deletions) || isPalindrome(s, i, j-1, deletions);
            }
        }
        return isPalindrome(s, i+1, j-1, deletions);
    }
}