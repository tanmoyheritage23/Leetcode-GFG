class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numPresent = Arrays.stream(nums).boxed().collect(Collectors.toSet());
        int longest = 0;
        int prevNum = Integer.MIN_VALUE;
        for(int num: nums) {
            int currNum = num;
            int count = 1;
            if((numPresent.contains(num - 1)) || (num == prevNum)) continue;
            while(numPresent.contains(currNum + 1)) {
                count++;
                currNum = currNum + 1;
            }
            longest = Math.max(longest, count);
            prevNum = num;
        }
        return longest;
    }
}