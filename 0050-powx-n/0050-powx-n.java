class Solution {
    public double myPow(double x, int n) {
        long nn = n ;
        if(n < 0){
            return 1/recursive(x, -nn);
        }
        return recursive(x, nn);
        
    }
    public double recursive(double x, long n){
        if(n == 0){
            return 1;
        }

        System.out.println(n);
        if(n%2 == 0){
            double halfAns = recursive(x, n/2);
            return halfAns * halfAns;
        }

        return x * recursive(x, n-1);
    }
}