class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low = 0, high = 0;
        for(int i=0;i<weights.length;i++){
            low = Math.max(low, weights[i]);
            high += weights[i];
        } 

        while(low <= high){
            int mid = (low + high) / 2;
            int weight = 0;
            int daysCount = 1;
            for(int i=0;i<weights.length;i++){
                if(weight + weights[i] <= mid){
                    weight += weights[i];
                } else {
                    daysCount++;
                    weight = weights[i];
                }
            }
            if(daysCount <= days){
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
}