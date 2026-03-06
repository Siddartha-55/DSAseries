class Solution {
    public String reverseStr(String s, int k) {
        char[] a = s.toCharArray();
        for(int i=0;i<a.length;i += 2*k){
            int m = i;
            int n = Math.min(i + k - 1, a.length - 1);
            while(m < n){
                char temp = a[m];
                a[m++] = a[n];
                a[n--] = temp;
            }
        }

        return new String(a);
    }
}