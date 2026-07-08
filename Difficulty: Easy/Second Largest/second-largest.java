class Solution {
    public int getSecondLargest(int[] arr) {
        // code here
        int n = arr.length;
        int largest = -1;
        for(int i = 0;i <= n-1;i++){
        if(arr[i]  > largest){
            largest = arr[i];
        }
        }
        int seclargest = -1;
        for(int i = 0;i <= n-1;i++){
            if(arr[i]  > seclargest && arr[i] != largest){
                seclargest = arr[i];
            }
        }
        return seclargest;
    }
}