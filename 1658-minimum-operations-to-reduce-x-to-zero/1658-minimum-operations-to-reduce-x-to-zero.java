class Solution {
    public int minOperations(int[] nums, int x) {
    int total = 0;
    for (int num : nums) total += num;

    int target = total - x;          // what the kept block must add up to
    if (target < 0) return -1;

    int left = 0;
    int longest = -1;                // -1 = no block found yet

    for (int right = 0; right < nums.length; right++) {
        target -= nums[right];       // add to the window

        while (target < 0) {         // too big: shrink from the left
            target += nums[left];
            left++;
        }

        if (target == 0) longest = Math.max(longest, right - left + 1);
    }

    return longest == -1 ? -1 : nums.length - longest;
}
}