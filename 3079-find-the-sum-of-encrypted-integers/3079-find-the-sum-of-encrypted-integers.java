class Solution {
    public int sumOfEncryptedInt(int[] nums) {
        int sum = 0;
        for (int i : nums){
            if (i>=10){
                sum += encrypt(i);
            }
            else {
                sum += i;
            }
        }
        return sum;
    }
    public static int encrypt(int x){
        int max  = Integer.MIN_VALUE;
        int len = String.valueOf(x).length();
        while (x!=0){
            int dig = x%10;
            max = Math.max(max,dig);
            x = x/10;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0;i<len;i++){
            sb.append(max);
        }
        return Integer.parseInt(sb.toString());
    }
}