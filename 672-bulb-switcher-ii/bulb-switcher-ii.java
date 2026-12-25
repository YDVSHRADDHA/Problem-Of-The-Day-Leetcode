class Solution {
    public int flipLights(int n, int presses) {

        if (presses == 0) {
            return 1;
        }

        Set<String> seen = new HashSet<>();

        // 16 possible combinations of 4 buttons
        for (int mask = 0; mask < 16; mask++) {

            // Count how many buttons are pressed odd times
            int count = Integer.bitCount(mask);

            // Check whether exactly 'presses' presses are possible
            if (count > presses) {
                continue;
            }

            if ((presses - count) % 2 != 0) {
                continue;
            }

            StringBuilder bulbs = new StringBuilder();

            // Generate final bulb configuration
            for (int i = 1; i <= n; i++) {

                int state = 1; // Initially ON

                // Button 1: All bulbs
                if ((mask & 1) != 0) {
                    state ^= 1;
                }

                // Button 2: Even bulbs
                if ((mask & 2) != 0 && i % 2 == 0) {
                    state ^= 1;
                }

                // Button 3: Odd bulbs
                if ((mask & 4) != 0 && i % 2 == 1) {
                    state ^= 1;
                }

                // Button 4: Positions 1, 4, 7, 10...
                if ((mask & 8) != 0 && (i - 1) % 3 == 0) {
                    state ^= 1;
                }

                bulbs.append(state);
            }

            seen.add(bulbs.toString());
        }

        return seen.size();
    }
}
