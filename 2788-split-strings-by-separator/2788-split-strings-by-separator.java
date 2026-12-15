import java.util.regex.Pattern;
class Solution {
    public List<String> splitWordsBySeparator(List<String> words, char separator) {
        List<String> list = new ArrayList<>();
        int n = words.size();
        for (int i = 0;i<n;i++){
            String word = words.get(i);
            String st[] = word.split(Pattern.quote(String.valueOf(separator)));
            for (int j = 0;j<st.length;j++){
                if (!st[j].isEmpty()){
                    list.add(st[j]);
                }
            }
        }
        return list;
    }
}