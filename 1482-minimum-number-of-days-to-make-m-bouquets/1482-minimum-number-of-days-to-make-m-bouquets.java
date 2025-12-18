class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        if(m * k > bloomDay.length) return -1;
        int low = bloomDay[0], high = bloomDay[0];
        int ans = -1;
        for(int i=0;i<bloomDay.length;i++){
            low = Math.min(low, bloomDay[i]);
            high = Math.max(high, bloomDay[i]);
        }

        while(low <= high){
            int mid = (low + high) / 2;
            int flowerCount = 0, bouquetsCount = 0;
            for(int i=0;i<bloomDay.length;i++){
                if(bloomDay[i] <= mid){
                    flowerCount++;
                } else {
                    flowerCount = 0;
                }
                if(flowerCount == k){
                    bouquetsCount++;
                    flowerCount = 0;
                }
            }
            if(bouquetsCount >= m){
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }
}