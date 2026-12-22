class Solution {
    public int minDeletion(String s, int k) {

        // Store the frequency of each lowercase English character.
        int cntarr[] = new int[26];

        // Count how many distinct characters are present in the string.
        int unique = 0;

        cntarr[0] = 0;

        // Build the frequency array and count distinct characters.
        for(int i = 0; i < s.length(); i++){

            // If the character appears for the first time,
            // increase the distinct character count.
            if(cntarr[s.charAt(i) - 'a'] == 0) unique++;

            // Increase the frequency of the current character.
            cntarr[s.charAt(i) - 'a']++;
        }

        // If the number of distinct characters is already <= k,
        // no deletion is required.
        if(unique <= k) return 0;

        int del = 0;

        // Remove characters until only k distinct characters remain.
        while(unique > k){

            int min = Integer.MAX_VALUE;
            int idx = -1;

            // Find the character having the smallest frequency.
            // Removing this character completely requires the
            // minimum number of deletions.
            for(int i = 0; i < 26; i++){

                if(cntarr[i] != 0 && cntarr[i] < min){
                    min = cntarr[i];
                    idx = i;
                }
            }

            // Remove this character completely:
            // 1. Decrease the number of distinct characters.
            // 2. Add its entire frequency to the deletion count.
            unique--;
            del += min;

            // Mark the character as completely removed.
            cntarr[idx] = 0;
        }

        // Return the minimum number of deletions required.
        return del;
    }
}