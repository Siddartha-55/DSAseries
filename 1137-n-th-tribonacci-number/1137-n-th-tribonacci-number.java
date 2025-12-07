class Solution {
    public int recursive(int n, int[] arr){
        if(n == 0){
            return n;
        }
        if(n == 1 || n == 2) return 1;

        if(arr[n] != 0){
            return arr[n];
        }
        
        arr[n] = recursive(n-1, arr) + recursive(n-2, arr) + recursive(n-3, arr);
        return arr[n];
    }
    public int tribonacci(int n) {
        int[] arr = new int[n+1];

        return recursive(n, arr);
    }
}