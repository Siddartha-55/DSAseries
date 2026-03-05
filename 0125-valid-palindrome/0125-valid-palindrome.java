class Solution {
    public boolean isPalindrome(String s) {
        String s1 = s.toLowerCase();
        String s2 = s1.replaceAll("[^a-z0-9]", "");
        System.out.println(s2);
        return helper(s2, 0);
    }
    public boolean helper(String s, int n){
        if(n == s.length()/2) return true;

        if(s.charAt(n) != s.charAt(s.length()-1-n)) return false;

        return helper(s, n+1);
    }
}