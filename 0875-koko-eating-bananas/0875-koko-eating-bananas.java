class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = piles[0], min = 1;
        int ans = 0;
        for(int i=0;i<piles.length;i++){
            max = Math.max(max, piles[i]);
        }

        while(min <= max){
            int mid = (max + min) / 2;
            int hrs = 0;
            for(int i=0;i<piles.length;i++){
                hrs += Math.ceil((double)piles[i] / (double)mid);
            }
            if(hrs <= h){
                ans = (int)mid;
                max = (int)mid - 1;
            } else {
                min = (int)mid + 1;
            }
        }
        return ans;
    }
}