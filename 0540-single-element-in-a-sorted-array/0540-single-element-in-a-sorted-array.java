class Solution {
    public int singleNonDuplicate(int[] arr) {
        int low = 0, high = arr.length - 1;
        if(high == 0) return arr[0];
        while(low <= high){
            int mid = (low + high) / 2;
            if(mid == 0 && arr[mid] != arr[mid+1]) return arr[mid];
            if(mid == arr.length - 1 && arr[mid] != arr[mid-1]) return arr[mid];
            if(arr[mid] != arr[mid-1] && arr[mid] != arr[mid+1]) return arr[mid];

            if(mid%2 == 0){
                if(arr[mid] == arr[mid-1]){
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else {
                if(arr[mid] == arr[mid+1]){
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }
        }
        return -1;
    }
}