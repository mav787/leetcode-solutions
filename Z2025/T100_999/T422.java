package Z2025.T100_999;

import java.util.*;

public class T422 {
    class Solution {
        public boolean validWordSquare(List<String> words) {
            int m = words.size();
            int n = 0;
            for(String word : words){
                n = Math.max(n, word.length());
            }

            if(m != n){
                return false;
            }

            for(int i = 0; i < m; i++){
                for(int j = 0; j < n; j++){
                    String word1 = words.get(i);
                    Character c1 = j < word1.length() ? word1.charAt(j) : null;

                    String word2 = words.get(j);
                    Character c2 = i < word2.length() ? word2.charAt(i) : null;

                    if(c1 != c2){
                        return false;
                    }
                }
            }

            return true;

        }
    }
}
