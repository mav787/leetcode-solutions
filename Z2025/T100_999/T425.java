package Z2025.T100_999;

import java.util.*;

public class T425 {
    class Solution {
        public List<List<String>> wordSquares(String[] words) {
            List<List<String>> res = new ArrayList<>();
            Map<String, List<String>> map = new HashMap<>();
            int n = words[0].length();

            // Map each prefix to all words starting with that prefix.
            for(String word : words){
                for(int i = 0; i <= n; i++){
                    String prefix = word.substring(0, i);
                    List<String> list = map.getOrDefault(prefix, new ArrayList<>());
                    list.add(word);
                    map.put(prefix, list);
                }
            }

            // backtrack
            helper(n, map, new ArrayList<>(), res);
            return res;
        }

        private void helper(int n, Map<String, List<String>> map, List<String> curr, List<List<String>> res){
            // A complete word square contains n words.
            if(curr.size() == n){
                res.add(new ArrayList<>(curr));
                return;
            }

            int row = curr.size();
            StringBuilder sb = new StringBuilder();

            // Build the required prefix for the next row
            // using the corresponding column of existing rows.
            for(String word : curr){
                sb.append(word.charAt(row));
            }

            String prefix = sb.toString();

            // No word can satisfy the required prefix.
            if(!map.containsKey(prefix)){
                return;
            }

            // Try every word matching the required prefix.
            for(String word : map.get(prefix)){
                curr.add(word);
                helper(n, map, curr, res);
                curr.remove(curr.size() - 1);
            }
        }
    }

}
