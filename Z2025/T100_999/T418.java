package Z2025.T100_999;

import java.util.*;

public class T418 {
    class Solution {
        public int wordsTyping(String[] sentence, int rows, int cols) {
            int index = 0;
            int res = 0;
            for(int i = 0; i < rows; i++){
                int curr = 0;
                while(curr + sentence[index].length() <= cols){
                    curr += sentence[index].length();
                    index++;
                    if(index == sentence.length){
                        res++;
                        index = 0;
                    }

                    curr++;
                }
            }

            return res;
        }
    }
}
