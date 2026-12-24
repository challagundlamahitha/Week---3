
class MaximumBitwiseORSubsets {
    int maxOR;
    int count;

    public int countMaxOrSubsets(int[] nums) {
        maxOR = 0;
        count = 0;

        // Find maximum possible OR
        for (int num : nums) {
            maxOR |= num;
        }

        // Start DFS
        dfs(nums, 0, 0);

        return count;
    }

    private void dfs(int[] nums, int index, int currentOR) {
        if (index == nums.length) {
            if (currentOR == maxOR) {
                count++;
            }
            return;
        }

        // Include current element
        dfs(nums, index + 1, currentOR | nums[index]);

        // Exclude current element
        dfs(nums, index + 1, currentOR);
    }
}
