class Solution {
    public boolean isPalindrome(String s) {
        String s1 = s.toLowerCase();
        String s2 = s1.replaceAll("[^a-zA-Z0-9]", "");
        
        return palindrome(s2, 0);
    }
    public boolean palindrome(String s, int i){
        if(i == s.length()/2){
            return true;
        }

        if(s.charAt(i) != s.charAt(s.length() - i - 1)){
            return false;
        }

        return palindrome(s, i+1);
    }
}