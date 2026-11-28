package Z2025.T100_999;

import java.util.*;

public class T420 {
    class Solution {
        public int strongPasswordChecker(String password) {
            int len = password.length();

            // Step 1: Count the missing character types.
            boolean hasLower = false;
            boolean hasUpper = false;
            boolean hasDigit = false;

            for (char c : password.toCharArray()) {
                if (Character.isLowerCase(c)) {
                    hasLower = true;
                }
                if (Character.isUpperCase(c)) {
                    hasUpper = true;
                }
                if (Character.isDigit(c)) {
                    hasDigit = true;
                }
            }

            int diversity = (hasLower ? 1 : 0)
                    + (hasUpper ? 1 : 0)
                    + (hasDigit ? 1 : 0);

            int missing = 3 - diversity;

            // Step 2: Identify all consecutive repeating groups.
            int replace = 0;
            int mod0 = 0;
            int mod1 = 0;

            int i = 0;
            while (i < len) {
                int j = i + 1;

                while (j < len && password.charAt(j) == password.charAt(i)) {
                    j++;
                }

                int k = j - i;

                if (k >= 3) {
                    // Every three repeating characters require one replacement.
                    replace += k / 3;

                    // Count groups where one or two deletions can eliminate
                    // the first required replacement.
                    if (k % 3 == 0) {
                        mod0++;
                    } else if (k % 3 == 1) {
                        mod1++;
                    }
                }

                i = j;
            }

            // Case 1: Password is too short.
            // Insertions can satisfy length, diversity, and repetition
            // requirements at the same time.
            if (len < 6) {
                return Math.max(6 - len, missing);
            }

            // Case 2: Password length is already valid.
            // Replacements can satisfy diversity and repetition
            // requirements at the same time.
            if (len <= 20) {
                return Math.max(replace, missing);
            }

            // Case 3: Password is too long.
            // We must delete len - 20 characters regardless of repetition.
            int mustDelete = len - 20;

            // Treat these mandatory deletions as a quota.
            // Use this quota to reduce the number of required replacements
            // as much as possible, since these deletions must happen anyway.
            int quota = mustDelete;

            // Priority 1: Groups with k % 3 == 0.
            // Spend 1 deletion from the quota to eliminate 1 replacement.
            int use = Math.min(quota, mod0);
            replace -= use;
            quota -= use;

            // Priority 2: Groups with k % 3 == 1.
            // Spend 2 deletions from the quota to eliminate 1 replacement.
            use = Math.min(quota / 2, mod1);
            replace -= use;
            quota -= use * 2;

            // Priority 3: All remaining replacement opportunities.
            // Once the cheaper opportunities are exhausted,
            // every additional replacement requires 3 deletions to eliminate.
            use = Math.min(quota / 3, replace);
            replace -= use;

            // All mandatory deletions must be counted in the final answer,
            // regardless of how many replacements they eliminate.
            // The remaining replacements can also fix missing character types.
            return mustDelete + Math.max(replace, missing);
        }
    }
}
