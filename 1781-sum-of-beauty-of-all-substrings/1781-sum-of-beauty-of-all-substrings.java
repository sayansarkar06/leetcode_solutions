class Solution {
    public int beautySum(String s) {
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            int freq[] = new int[26];

            for (int j = i; j < s.length(); j++) {
                freq[s.charAt(j) - 'a']++;

                int maxcount = 0;
                int mincount = Integer.MAX_VALUE;

                for (int k = 0; k < 26; k++) {
                    if (freq[k] > 0) {
                        maxcount = Math.max(maxcount, freq[k]);
                        mincount = Math.min(mincount, freq[k]);
                    }
                }

                sum += maxcount - mincount;
            }
        }

        return sum;
    }
}
