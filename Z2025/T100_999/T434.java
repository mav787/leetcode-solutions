package Z2025.T100_999;

import java.util.*;

public class T434 {
    class Solution {
        public int countSegments(String s) {
            String trimmed = s.trim();
            if (trimmed.equals("")) {
                return 0;
            }
            return trimmed.split("\\s+").length;
        }
    }

}
