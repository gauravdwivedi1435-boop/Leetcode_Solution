class Solution {
    public int minimumBuckets(String s) {
        int n = s.length();
        int feed = 0;

        // 1. Handle single-character edge case ("H")
        if (n == 1 && s.charAt(0) == 'H') {
            return -1;
        }

        // 2. Check start and end boundaries
        if (n > 1) {
            if (s.charAt(0) == 'H' && s.charAt(1) != '.') {
                return -1;
            }
            if (s.charAt(n - 1) == 'H' && s.charAt(n - 2) != '.') {
                return -1;
            }
        }

        // 3. Single loop to validate and greedily place buckets
        for (int i = 0; i < n; i++) {
            if (i > 0 && i < n - 1) {
                if (s.charAt(i) == 'H' && s.charAt(i - 1) != '.' && s.charAt(i + 1) != '.') {
                    return -1;
                }
            }
            if (s.charAt(i) == 'H') {
                if (i + 1 < n && s.charAt(i + 1) == '.') {
                    feed++;
                    i += 2; // Bucket at i+1 feeds both i and i+2
                } else if (i - 1 >= 0 && s.charAt(i - 1) == '.') {
                    feed++; // Right is blocked, so bucket goes on the left (i-1)
                } else {
                    return -1; // Left is also blocked (catches cases skipped by i += 2)
                }
            }
        }

        // 4. Return feed instead of not_feed
        return feed;
    }
}
