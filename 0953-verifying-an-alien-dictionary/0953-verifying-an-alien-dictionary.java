class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        int n = words.length;
        int m = order.length();
        LinkedHashMap<Character,Integer> map = new LinkedHashMap<>();
        for (int i = 0;i<m;i++){
            map.put(order.charAt(i),i);
        }
        for (int i = 0;i<n-1;i++){
            String word1 = words[i];
            String word2 = words[i+1];
            for (int j = 0;j<Math.min(word1.length(),word2.length());j++){
                if (word1.charAt(j)!=word2.charAt(j)){
                    if (map.get(word1.charAt(j))>map.get(word2.charAt(j))){
                        return false;
                    }
                    break;
                }
            }
            if (word1.length()>word2.length() && word1.startsWith(word2)){
                return false;
            }
        }
        return true;
    }
}