class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        int n = s.length();
        for (int i = 0;i<n;i++){
            if (i%2!=0){
                char j = s.charAt(i-1);
                int k = s.charAt(i)-'0';
                char l = (char)(j+k);
                sb.setCharAt(i,l);
            }
        }
        return sb.toString();
    }
}