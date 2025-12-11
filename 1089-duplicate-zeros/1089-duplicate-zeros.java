class Solution {
    public void duplicateZeros(int[] arr) {
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<arr.length;i++){
            if(!q.isEmpty()){
                int temp = q.poll();
                q.offer(arr[i]);
                arr[i] = temp;
            }
            if(arr[i] == 0){
                if(i == arr.length-1) break;
                i++;
                q.offer(arr[i]);
                arr[i] = 0;
            }
        }
    }
}