package Z2025.T100_999;

import java.util.*;

public class T433 {
    class Solution {
        public int minMutation(String startGene, String endGene, String[] bank) {
            Set<String> set = new HashSet<>();
            for(String s : bank){
                set.add(s);
            }

            Queue<String> queue = new LinkedList<>();
            queue.offer(startGene);
            int res = 0;

            while(!queue.isEmpty()){
                int size = queue.size();
                for(int i = 0; i < size; i++){
                    String curr = queue.poll();
                    set.remove(curr);

                    if(curr.equals(endGene)){
                        return res;
                    }

                    for(String next : set){
                        if(isValid(next, curr)){
                            queue.offer(next);
                        }
                    }
                }

                res++;
            }

            return -1;
        }

        private boolean isValid(String next, String curr){
            int diff = 0;
            for(int i = 0; i < next.length(); i++){
                if(next.charAt(i) != curr.charAt(i)){
                    diff++;
                }
                if(diff > 1){
                    return false;
                }
            }

            return diff == 1;
        }
    }
}
