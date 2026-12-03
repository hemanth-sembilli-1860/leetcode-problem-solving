class Solution {
    public String removeOccurrences(String s, String part) {
        int n = s.length();
        for (int i = 0;i<n;i++){
            s = s.replaceFirst(part,"");
        }
        return s;
    }
}