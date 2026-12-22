class Solution {
    public int solve(int[] nums, int target, int index) {
        if (index == nums.length - 1) {
            if (target == 0 && nums[index] == 0) return 2;
            if (target == 0 || target == nums[index]) return 1;
            return 0;
        }

        int pick = 0;
        if (target >= nums[index]) {
            pick = solve(nums, target - nums[index], index + 1);
        }

        int notPick = solve(nums, target, index + 1);

        return pick + notPick;
    }

    public int findTargetSumWays(int[] nums, int target) {
        int sum = 0;
        for (int num : nums) sum += num;

        if (Math.abs(target) > sum) return 0;

        int sumRequired = sum + target;
        if (sumRequired % 2 != 0) return 0;

        int sum1Required = sumRequired / 2;

        return solve(nums, sum1Required, 0);
    }
}