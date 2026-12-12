class Solution {
    public int getLeastFrequentDigit(int n) {
        int arr[] = new int[10];
        while (n!=0){
            int dig = n%10;
            arr[dig]++;
            n = n/10;
        }
        int ans = Integer.MAX_VALUE;
        for (int i = 0;i<arr.length;i++){
            if (arr[i]>0)
            ans = Math.min(ans,arr[i]);
        }
        for (int i = 0;i<arr.length;i++){
            if (arr[i] == ans){
                return i;
            }
        }
        return -1;
    }
}