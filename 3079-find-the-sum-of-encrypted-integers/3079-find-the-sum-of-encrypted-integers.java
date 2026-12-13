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
        int max  = 0;
        int c = 0;
        while (x!=0){
            int dig = x%10;
            max = Math.max(max,dig);
            x = x/10;
            c++;
        }
        int encrypted = 0;
        while (c-- >0){
            encrypted = encrypted*10+max;
        }
        return encrypted;
    }
}