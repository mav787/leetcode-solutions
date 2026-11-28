package Z2025.T100_999;

import java.util.*;

public class T423 {
    class Solution {
        public String originalDigits(String s) {
            int[] count = new int[26];
            for (char c : s.toCharArray()) {
                count[c - 'a']++;
            }

            int[] digits = new int[10];

            // Identify digits with globally unique characters.
            digits[0] = count['z' - 'a'];
            digits[2] = count['w' - 'a'];
            digits[4] = count['u' - 'a'];
            digits[6] = count['x' - 'a'];
            digits[8] = count['g' - 'a'];

            // Remove contributions from previously identified digits.
            digits[3] = count['h' - 'a'] - digits[8];
            digits[5] = count['f' - 'a'] - digits[4];
            digits[7] = count['s' - 'a'] - digits[6];

            // Identify the remaining digits.
            digits[1] = count['o' - 'a'] - digits[0] - digits[2] - digits[4];
            digits[9] = count['i' - 'a'] - digits[5] - digits[6] - digits[8];

            // Construct the result in ascending order.
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 10; i++) {
                for (int j = 0; j < digits[i]; j++) {
                    sb.append((char)(i + '0'));
                }
            }

            return sb.toString();
        }
    }
}
