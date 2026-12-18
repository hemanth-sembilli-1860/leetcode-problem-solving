class Solution {
    public String freqAlphabets(String s) {
        HashMap<String,Character> map = new HashMap<>();
        for (int i = 1;i<=26;i++){
            if (i<10){
                map.put(String.valueOf(i),(char)('a'+i-1));
            }
            else {
                map.put(String.valueOf(i)+"#",(char)('a'+i-1));
            }
        }
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        for (int i = 0;i<n;i++){
            if (i+2<n && s.charAt(i+2) == '#'){
                sb.append(map.get(s.substring(i,i+3)));
                i = i+2;
            }
            else {
                sb.append(map.get(s.substring(i,i+1)));
            }
        }
        return sb.toString();
    }
}