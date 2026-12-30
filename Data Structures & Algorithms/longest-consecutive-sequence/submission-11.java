class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0)
            return 0;

        Set<Integer> values = new HashSet<>(nums.length);
        for (var n : nums) {
            values.add(n);
        }

        int maxSize = 0;

        // Identify potential starts & their longest consecutive series
        for (var n : values) {
            if (!values.contains(n - 1)) {
                int res = 1;

                while (values.contains(n + 1)) {
                    res += 1;
                    n += 1;
                }

                maxSize = Math.max(maxSize, res);
            };
        }

        return maxSize;
    }
}
